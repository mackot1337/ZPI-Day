package com.example.zpi.repository;

import com.example.zpi.entity.ProgramEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProgramEventRepository extends JpaRepository<ProgramEvent, Long> {

    List<ProgramEvent> findByProgram_IdOrderByStartAsc(Long programId);
}
