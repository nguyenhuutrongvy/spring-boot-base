package com.example.insurance.service;

import com.example.insurance.constant.Operation;
import com.example.insurance.dto.SearchRequestDto;
import com.example.insurance.service.strategy.model.ResolvedSearchRequest;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.metamodel.Attribute;
import jakarta.persistence.metamodel.PluralAttribute;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Component
public class RequestValueResolver {

    public <T> ResolvedSearchRequest resolve(Root<T> root, SearchRequestDto dto) {
        Class<?> targetType = resolveTargetType(root, dto);

        return switch (dto.getOperation()) {
            case BETWEEN -> new ResolvedSearchRequest(
                    dto.getColumn(),
                    dto.getOperation(),
                    dto.getJoinTable(),
                    null,
                    Arrays.stream(dto.getValue().split(","))
                            .map(String::trim)
                            .map(raw -> convert(raw, targetType))
                            .toList()
            );
            case IN -> new ResolvedSearchRequest(
                    dto.getColumn(),
                    dto.getOperation(),
                    dto.getJoinTable(),
                    null,
                    Arrays.stream(dto.getValue().split(","))
                            .map(String::trim)
                            .map(raw -> convert(raw, targetType))
                            .toList()
            );
            default -> new ResolvedSearchRequest(
                    dto.getColumn(),
                    dto.getOperation(),
                    dto.getJoinTable(),
                    convert(dto.getValue(), targetType),
                    List.of()
            );
        };
    }

    private <T> Class<?> resolveTargetType(Root<T> root, SearchRequestDto dto) {
        if (dto.getOperation() != Operation.JOIN) {
            Path<?> path = root.get(dto.getColumn());
            return path.getJavaType();
        }

        Attribute<?, ?> attribute = root.getModel().getAttribute(dto.getJoinTable());
        Class<?> joinedType = attribute instanceof PluralAttribute<?, ?, ?> pluralAttribute
                ? pluralAttribute.getElementType().getJavaType()
                : attribute.getJavaType();

        try {
            return joinedType.getDeclaredField(dto.getColumn()).getType();
        } catch (NoSuchFieldException exception) {
            throw new IllegalArgumentException("Unknown joined column: " + dto.getJoinTable() + "." + dto.getColumn(), exception);
        }
    }

    private Object convert(String rawValue, Class<?> targetType) {
        if (String.class.equals(targetType)) {
            return rawValue;
        }
        if (Long.class.equals(targetType) || long.class.equals(targetType)) {
            return Long.valueOf(rawValue);
        }
        if (Integer.class.equals(targetType) || int.class.equals(targetType)) {
            return Integer.valueOf(rawValue);
        }
        if (Double.class.equals(targetType) || double.class.equals(targetType)) {
            return Double.valueOf(rawValue);
        }
        if (BigDecimal.class.equals(targetType)) {
            return new BigDecimal(rawValue);
        }
        if (Boolean.class.equals(targetType) || boolean.class.equals(targetType)) {
            return Boolean.valueOf(rawValue);
        }
        if (UUID.class.equals(targetType)) {
            return UUID.fromString(rawValue);
        }
        if (Enum.class.isAssignableFrom(targetType)) {
            @SuppressWarnings({"unchecked", "rawtypes"})
            Object enumValue = Enum.valueOf((Class<? extends Enum>) targetType.asSubclass(Enum.class), rawValue.toUpperCase());
            return enumValue;
        }

        return rawValue;
    }
}
