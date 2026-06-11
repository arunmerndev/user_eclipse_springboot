package com.ownproject.spring_boot_user_mangement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ownproject.spring_boot_user_mangement.entitymodel.UserEntity;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long>{
}