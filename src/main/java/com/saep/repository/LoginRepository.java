package com.saep.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.saep.entities.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {

}