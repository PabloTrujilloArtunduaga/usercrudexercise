package com.usercrud.usercrudexercise.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.usercrud.usercrudexercise.models.User;

public interface UserRepository extends JpaRepository<User, Long>{

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);
}
 