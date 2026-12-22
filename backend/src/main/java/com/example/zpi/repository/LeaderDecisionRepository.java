package com.example.zpi.repository;

import com.example.zpi.entity.LeaderDecision;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaderDecisionRepository extends JpaRepository<LeaderDecision, Long> {

    List<LeaderDecision> findByProject_ZpiDay_IdOrderByProject_Team_NameAsc(Long zpiDayId);
}
