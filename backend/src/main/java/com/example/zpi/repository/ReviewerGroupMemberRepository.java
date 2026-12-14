package com.example.zpi.repository;

import com.example.zpi.entity.ReviewerGroupMember;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReviewerGroupMemberRepository extends JpaRepository<ReviewerGroupMember, Long> {
    Optional<ReviewerGroupMember> findByPersonId(Long personId);
}
