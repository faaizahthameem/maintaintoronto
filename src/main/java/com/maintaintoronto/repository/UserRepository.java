package com.maintaintoronto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.maintaintoronto.model.User;

public interface UserRepository extends JpaRepository<User, String> {

}
