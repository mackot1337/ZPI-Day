package com.example.zpi.service.Impl;

import com.example.zpi.entity.Rule;
import com.example.zpi.entity.SubmissionDeadline;
import com.example.zpi.exception.ResourceNotFoundException;
import com.example.zpi.payload.RuleDto;
import com.example.zpi.payload.RulesAndDeadlinesDto;
import com.example.zpi.payload.SubmissionDeadlineDto;
import com.example.zpi.repository.RuleRepository;
import com.example.zpi.repository.SubmissionDeadlineRepository;
import com.example.zpi.repository.ZpiDayRepository;
import com.example.zpi.service.RulesAndDeadlinesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RulesAndDeadlinesImpl  implements RulesAndDeadlinesService {

    private final SubmissionDeadlineRepository submissionDeadlineRepository;
    private final RuleRepository ruleRepository;
    private final ZpiDayRepository zpiDayRepository;

    @Override
    @Transactional(readOnly = true)
    public RulesAndDeadlinesDto getRulesAndDeadlines(Long zpiDayId){
        LocalDate date = zpiDayRepository.findById(zpiDayId)
                        .orElseThrow(() -> new ResourceNotFoundException("ZPI-Day o podanym id nie istnieje", "id", zpiDayId)).getDate();

        List<RuleDto> rules = ruleRepository.findByZpiDayIdOrderByIdAsc(zpiDayId)
                .stream()
                .map(rule -> toRuleDto(rule,zpiDayId))
                .toList();
        List<SubmissionDeadlineDto> deadlines = submissionDeadlineRepository
                .findByZpiDayIdOrderByDeadlineAsc(zpiDayId)
                .stream()
                .map(deadline -> toDeadlineDto(deadline,zpiDayId))
                .toList();

        RulesAndDeadlinesDto dto = new RulesAndDeadlinesDto();
        dto.setZpiDayId(zpiDayId);
        dto.setDate(date);
        dto.setRules(rules);
        dto.setDeadlines(deadlines);

        return dto;
    }

    private RuleDto toRuleDto(Rule rule, Long zpiDayId){
        return new RuleDto(rule.getId(), zpiDayId, rule.getContent());
    }

    private SubmissionDeadlineDto toDeadlineDto(SubmissionDeadline submissionDeadline, Long zpidayId){
        return new SubmissionDeadlineDto(submissionDeadline.getId(), zpidayId, submissionDeadline.getMaterialType(), submissionDeadline.getDeadline());
    }

}
