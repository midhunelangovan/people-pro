package com.peoplepro.authservice.repository;

import com.peoplepro.authservice.EntityModel.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findUserByEmailAndIsActive(String userName, Boolean isActive);
}
