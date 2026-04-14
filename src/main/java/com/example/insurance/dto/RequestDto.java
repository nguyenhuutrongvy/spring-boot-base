package com.example.insurance.dto;

import com.example.insurance.constant.GlobalOperator;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class RequestDto {

    @Valid
    @NotEmpty
    private List<SearchRequestDto> searchRequestDto;

    @NotNull
    private GlobalOperator globalOperator;

    public List<SearchRequestDto> getSearchRequestDto() {
        return searchRequestDto;
    }

    public void setSearchRequestDto(List<SearchRequestDto> searchRequestDto) {
        this.searchRequestDto = searchRequestDto;
    }

    public GlobalOperator getGlobalOperator() {
        return globalOperator;
    }

    public void setGlobalOperator(GlobalOperator globalOperator) {
        this.globalOperator = globalOperator;
    }
}
