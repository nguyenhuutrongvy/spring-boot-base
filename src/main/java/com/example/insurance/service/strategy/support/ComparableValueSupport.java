package com.example.insurance.service.strategy.support;

@SuppressWarnings("rawtypes")
public final class ComparableValueSupport {

    private ComparableValueSupport() {
    }

    public static Comparable asComparable(Object value) {
        if (!(value instanceof Comparable<?> comparable)) {
            throw new IllegalArgumentException("Filter value must be comparable");
        }
        return comparable;
    }
}
