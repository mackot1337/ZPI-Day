package com.example.zpi.service;

import com.example.zpi.payload.RulesAndDeadlinesDto;

public interface RulesAndDeadlinesService {
    RulesAndDeadlinesDto getRulesAndDeadlines(Long zpiDayId);
}
