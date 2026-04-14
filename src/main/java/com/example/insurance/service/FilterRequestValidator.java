package com.example.insurance.service;

import com.example.insurance.constant.Operation;
import com.example.insurance.dto.RequestDto;
import com.example.insurance.dto.SearchRequestDto;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class FilterRequestValidator {

    public void validate(RequestDto requestDto) {
        for (SearchRequestDto filter : requestDto.getSearchRequestDto()) {
            validateFilter(filter);
        }
    }

    private void validateFilter(SearchRequestDto filter) {
        if (filter.getOperation() == Operation.JOIN && !StringUtils.hasText(filter.getJoinTable())) {
            throw new IllegalArgumentException("joinTable is required when operation is JOIN");
        }

        if (filter.getOperation() == Operation.BETWEEN && filter.getValue().split(",").length != 2) {
            throw new IllegalArgumentException("BETWEEN expects value format 'min,max'");
        }

        if (filter.getOperation() == Operation.IN && filter.getValue().split(",").length < 1) {
            throw new IllegalArgumentException("IN expects value format 'a,b,c'");
        }
    }
}
