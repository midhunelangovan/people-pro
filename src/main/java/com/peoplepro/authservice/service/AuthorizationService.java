package com.peoplepro.authservice.service;

import com.peoplepro.ExceptionHandler.Exceptions.AccessDeniedException;
import com.peoplepro.authservice.EntityModel.UserEntity;
import com.peoplepro.authservice.Enum.AuthorizationConstants;
import com.peoplepro.authservice.Util.AuthUtils;
import com.peoplepro.authservice.Util.UserResponse;
import com.peoplepro.authservice.Util.UserRequest;
import com.peoplepro.authservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.auth0.jwt.JWT;

import java.time.ZonedDateTime;

import static com.auth0.jwt.algorithms.Algorithm.HMAC512;

@Service
public class AuthorizationService {

    private final UserRepository userRepository;

    @Value("${auth.jwt.secret}")
    private String secretKey;

    @Value(("${jwt.expiration}"))
    private Long tokenExpiryTime;

    public AuthorizationService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse validateUserLogin(UserRequest userRequest) {
        UserEntity userEntity = userRepository.findUserByEmailAndIsActive(userRequest.getUserName(), true);
        if (userEntity == null) {
            throw new AccessDeniedException("AUTH_40401");
        }
        if (!AuthUtils.validatePassword(userRequest.getPassword(), userEntity.getPassword())) {
            throw new AccessDeniedException("AUTH_40402");
        }
        userEntity.setLastLoginAt(ZonedDateTime.now());
        userRepository.save(userEntity);

        String token = createToken(userEntity);

        UserResponse response = new UserResponse();
        response.setIsLoggedIn(true);
        response.setToken(token);
        return response;
    }

    private String createToken(UserEntity userEntity) {
        Long employeeId = null;
        if(userEntity.getEmployee() != null) {
            employeeId = userEntity.getEmployee().getId();
        }
        return (JWT.create().withSubject(userEntity.getEmail())
                .withClaim(AuthorizationConstants.EMAIL.getField(), userEntity.getEmail())
                .withClaim(AuthorizationConstants.USER_ID.getField(),userEntity.getId() )
                .withClaim(AuthorizationConstants.EMPLOYEE_ID.getField(), employeeId)
                .withClaim(AuthorizationConstants.USER_ROLE.getField(), userEntity.getRole().toString())
                .withClaim(AuthorizationConstants.EXPIRY.getField(), System.currentTimeMillis() + tokenExpiryTime)
                .sign(HMAC512(secretKey.getBytes())));
    }

}
