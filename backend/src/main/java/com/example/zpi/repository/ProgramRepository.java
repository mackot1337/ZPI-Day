package com.example.zpi.repository;

import com.example.zpi.entity.Program;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProgramRepository extends JpaRepository<Program, Long> {

    Optional<Program> findByZpiDay_Id(Long zpiDayId);
}
