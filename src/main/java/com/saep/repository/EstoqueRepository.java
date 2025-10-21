package com.saep.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.saep.entities.Estoque;

public interface EstoqueRepository extends JpaRepository<Estoque, Long> {

}