package com.peoplepro.authservice.service;

import com.peoplepro.Enum.EmployeeStatus;
import com.peoplepro.ExceptionHandler.Exceptions.DataValidationException;
import com.peoplepro.authservice.DataModel.User;
import com.peoplepro.authservice.EntityModel.UserEntity;
import com.peoplepro.authservice.Mapper.UserMapper;
import com.peoplepro.authservice.Util.AuthUtils;
import com.peoplepro.authservice.Util.UserUtils;
import com.peoplepro.authservice.repository.UserRepository;
import com.peoplepro.ExceptionHandler.Exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public List<User> getAllUsers() {
        List<UserEntity> users = userRepository.findAll();
        return userMapper.toDtoList(users);
    }

    public User getById(Long id) {
        Optional<UserEntity> userEntity = userRepository.findById(id);
        if(userEntity.isEmpty()){
            throw new ResourceNotFoundException("AUTH_404");
        }
        User user = userMapper.toDto(userEntity.get());
        return user;
    }

    public User createUser(User user) {
        user.setCreatedAt(ZonedDateTime.now());
        UserEntity userEntity = userMapper.toEntity(user);
        userEntity.setIsActive(true);
        User userResult = userMapper.toDto(userRepository.save(userEntity));
        return userResult;
    }

    public User updateUser(Long id, User user) {
        Optional<UserEntity> userEntity = userRepository.findById(id);
        if(userEntity.isEmpty()){
            throw new RuntimeException("AUTH_404");
        }
        UserEntity userRes = userRepository.save(userMapper.toEntity(user));
        User userResult = userMapper.toDto(userRes);
        return  userResult;
    }

    public void deactivateUserById(Long id) {
        Optional<UserEntity> userEntity = userRepository.findById(id);
        if(userEntity.isEmpty()){
            throw new RuntimeException("AUTH_404");
        }
        UserEntity user = userEntity.get();
        user.setIsActive(false);
        if(user.getEmployee() != null) {
            user.getEmployee().setStatus(EmployeeStatus.INACTIVE);
        }
        userRepository.save(userEntity.get());
    }

    public User getMyUserProfile(Long id) {
        Optional<UserEntity> userDetails = userRepository.findById(id);
        if(userDetails.isEmpty()){
            throw new ResourceNotFoundException("AUTH_404");
        }
        return userMapper.toDto(userDetails.get());
    }

    public void resetPassword(Map<String, String> updatePassword) {
        Long id = UserUtils.getUserIdFromSpringContext();
        Optional<UserEntity> userEntity = userRepository.findById(id);
        if(userEntity.isPresent()){
            UserEntity user = userEntity.get();
            if(AuthUtils.validatePassword(updatePassword.get("oldPassword"), user.getPassword())) {
                String newPassword = AuthUtils.encryptPassword(updatePassword.get("newPassword"));
                user.setPassword(newPassword);
                userRepository.save(user);
            }
            else{
                throw new DataValidationException("AUTH_40402");
            }
        }
    }
}
