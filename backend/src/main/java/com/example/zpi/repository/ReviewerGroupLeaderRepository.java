package com.example.zpi.repository;

import com.example.zpi.entity.ReviewerGroupLeader;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReviewerGroupLeaderRepository extends JpaRepository<ReviewerGroupLeader, Long> {
    Optional<ReviewerGroupLeader> findByPersonId(Long personId);
}
