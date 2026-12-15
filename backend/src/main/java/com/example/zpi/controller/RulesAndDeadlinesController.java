package com.example.zpi.controller;

import com.example.zpi.payload.RulesAndDeadlinesDto;
import com.example.zpi.service.RulesAndDeadlinesService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/editions/{zpiDayId}/rules-and-deadlines")
@RequiredArgsConstructor
public class RulesAndDeadlinesController {
    private final RulesAndDeadlinesService rulesAndDeadlinesService;

    @GetMapping
    public ResponseEntity<RulesAndDeadlinesDto> getRulesAndDeadlines(@PathVariable Long zpiDayId){
        RulesAndDeadlinesDto rulesAndDeadlinesDto = rulesAndDeadlinesService.getRulesAndDeadlines(zpiDayId);
        return new ResponseEntity<>(rulesAndDeadlinesDto, HttpStatus.OK);
    }
}
