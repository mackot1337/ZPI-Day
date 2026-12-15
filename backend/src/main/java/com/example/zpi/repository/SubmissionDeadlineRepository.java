package com.example.zpi.repository;

import com.example.zpi.entity.SubmissionDeadline;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;



public interface SubmissionDeadlineRepository extends JpaRepository<SubmissionDeadline, Long> {
    List<SubmissionDeadline> findByZpiDayIdOrderByDeadlineAsc(Long zpiDayId);
}
