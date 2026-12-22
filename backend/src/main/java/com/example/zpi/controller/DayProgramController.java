package com.example.zpi.controller;

import com.example.zpi.payload.DayProgramDto;
import com.example.zpi.security.AccountUserDetails;
import com.example.zpi.service.DayProgramService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/editions/{zpiDayId}/program")
@RequiredArgsConstructor
public class DayProgramController {

    private final DayProgramService dayProgramService;

    @GetMapping
    public ResponseEntity<DayProgramDto> getDayProgram(@PathVariable Long zpiDayId) {
        DayProgramDto program = dayProgramService.getDayProgram(zpiDayId);
        return new ResponseEntity<>(program, HttpStatus.OK);
    }

    @PostMapping("/events")
    public ResponseEntity<DayProgramDto> addEvent(@PathVariable Long zpiDayId,
                                                  @RequestBody DayProgramDto.Request request,
                                                  @AuthenticationPrincipal AccountUserDetails user) {
        Long personId = user.getAccount().getPerson().getId();
        DayProgramDto program = dayProgramService.addEvent(zpiDayId, request, personId);
        return new ResponseEntity<>(program, HttpStatus.OK);
    }
}
