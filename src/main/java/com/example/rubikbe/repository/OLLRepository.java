package com.example.rubikbe.repository;

import com.example.rubikbe.model.OLL;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OLLRepository extends JpaRepository<OLL, Long> {
    List<OLL> findByType(String type);
    List<OLL> findByNameContainingIgnoreCase(String name);
}
