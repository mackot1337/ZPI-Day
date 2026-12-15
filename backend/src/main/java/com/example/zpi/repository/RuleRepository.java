package com.example.zpi.repository;

import com.example.zpi.entity.Rule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface RuleRepository extends JpaRepository<Rule, Long> {
    List<Rule> findByZpiDayIdOrderByIdAsc(Long zpiDayId);
}
