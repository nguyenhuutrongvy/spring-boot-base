package com.example.insurance.service.strategy.model;

import com.example.insurance.constant.Operation;

import java.util.List;

public class ResolvedSearchRequest {

    private final String column;
    private final Operation operation;
    private final String joinTable;
    private final Object singleValue;
    private final List<Object> values;

    public ResolvedSearchRequest(String column, Operation operation, String joinTable, Object singleValue, List<Object> values) {
        this.column = column;
        this.operation = operation;
        this.joinTable = joinTable;
        this.singleValue = singleValue;
        this.values = values;
    }

    public String getColumn() {
        return column;
    }

    public Operation getOperation() {
        return operation;
    }

    public String getJoinTable() {
        return joinTable;
    }

    public Object getSingleValue() {
        return singleValue;
    }

    public List<Object> getValues() {
        return values;
    }
}
