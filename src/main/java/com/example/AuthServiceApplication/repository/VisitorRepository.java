package com.example.AuthServiceApplication.repository;


import com.example.AuthServiceApplication.entity.Visitor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VisitorRepository extends JpaRepository<Visitor, Long> {
}

