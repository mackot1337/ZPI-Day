package com.example.zpi.service;

import com.example.zpi.payload.DayProgramDto;

public interface DayProgramService {
    DayProgramDto getDayProgram(Long zpiDayId);

    DayProgramDto addEvent(Long zpiDayId, DayProgramDto.Request request, Long personId);
}
