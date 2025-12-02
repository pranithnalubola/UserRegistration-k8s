package com.springboot.sampleProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.sampleProject.entity.Entity;

public interface K8sRepository extends JpaRepository<Entity, Long> {

}
