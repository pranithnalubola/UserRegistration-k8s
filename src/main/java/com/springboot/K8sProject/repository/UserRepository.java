package com.springboot.K8sProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.K8sProject.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}