package com.example.rubikbe.repository;

import com.example.rubikbe.model.PLL;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PLLRepository extends JpaRepository<PLL, Long> {
    List<PLL> findByType(String type);
    List<PLL> findByNameContainingIgnoreCase(String name);
}
