# Spring Boot Dynamic Filter — Skill Document

## Objective
Generate the complete codebase for a **Dynamic Filter** system in Spring Boot using **JPA Specification + Strategy Pattern**. This system allows the client (frontend) to send a flexible list of filter conditions (column, operation, value) and combine them using AND or OR logic.

---

## Architecture Overview

```
POST /api/v1/filter/specification
      │
      ▼
  RequestDto
  ├── List<SearchRequestDto>
  │     ├── column     : entity field name
  │     ├── value      : raw filter value (String from frontend)
  │     ├── operation  : EQUAL | LIKE | BETWEEN | IN | JOIN | ...
  │     └── joinTable  : relationship name for JOIN (only used with JOIN operation)
  └── globalOperator   : AND | OR

      ▼
  FilterSpecificationImpl (Orchestrator)
  ├── strategyMap        : Map<Operation, FilterStrategy>
  └── logicalStrategyMap : Map<GlobalOperator, GlobalOperatorStrategy>
        │
        ├── [Loop over each SearchRequestDto]
        │     └── FilterStrategy.buildPredicate() → Predicate
        │
        └── GlobalOperatorStrategy.combine(Predicate[]) → combined Predicate
              │
              ▼
         JpaRepository.findAll(Specification) → List<Entity>
```

---

## Directory Structure

```
src/main/java/com/example/
├── constant/
│   ├── GlobalOperator.java          ← Enum: AND, OR
│   └── Operation.java               ← Enum: EQUAL, LIKE, BETWEEN, IN, JOIN, ...
│
├── controller/
│   └── FilterController.java        ← REST endpoint receiving RequestDto
│
├── dto/
│   ├── RequestDto.java              ← Wrapper: List<SearchRequestDto> + GlobalOperator
│   └── SearchRequestDto.java        ← Single filter condition: column, value, operation, joinTable
│
├── domain/
│   └── YourEntity.java              ← JPA Entity (Student, Product, etc.)
│
├── repository/
│   └── YourEntityRepository.java    ← extends JpaRepository + JpaSpecificationExecutor
│
└── service/
    ├── FiltersSpecification.java        ← Interface: getSearchSpecification(List, GlobalOperator)
    ├── impl/
    │   └── FilterSpecificationImpl.java ← Orchestrator: injects 2 strategy maps
    └── strategy/
        ├── FilterStrategy.java          ← Interface: buildPredicate(Root, CB, DTO)
        ├── GlobalOperatorStrategy.java  ← Interface: combine(CB, Predicate[])
        └── impl/
            ├── EqualStrategy.java       → Operation.EQUAL
            ├── LikeStrategy.java        → Operation.LIKE
            ├── GreaterThanStrategy.java → Operation.GREATER_THAN
            ├── LessThanStrategy.java    → Operation.LESS_THAN
            ├── BetweenStrategy.java     → Operation.BETWEEN
            ├── InStrategy.java          → Operation.IN
            ├── JoinStrategy.java        → Operation.JOIN
            ├── AndOperatorStrategy.java → GlobalOperator.AND
            └── OrOperatorStrategy.java  → GlobalOperator.OR
```

---

## Files to Generate

### 1. Enums

#### `Operation.java`
```java
public enum Operation {
    EQUAL,
    LIKE,
    GREATER_THAN,
    LESS_THAN,
    BETWEEN,   // value format: "min,max"
    IN,        // value format: "a,b,c"
    JOIN       // joinTable must be provided
}
```

#### `GlobalOperator.java`
```java
public enum GlobalOperator {
    AND, OR;
}
```

---

### 2. DTOs

#### `SearchRequestDto.java`
```java
@Getter
@Setter
public class SearchRequestDto {
    private String column;
    private String value;       // raw String from frontend
    private Operation operation;
    private String joinTable;   // only used when operation = JOIN
}
```

> **Boundary Principle**: Input data must be validated at the DTO/Controller boundary before entering the service layer.
> Future improvement: add `@Valid` + `@NotBlank` + `List<String> values` for BETWEEN/IN operations.

#### `RequestDto.java`
```java
@Getter
@Setter
public class RequestDto {
    private List<SearchRequestDto> searchRequestDto;
    private GlobalOperator globalOperator;
}
```

---

### 3. FilterStrategy Interface

```java
// package: service.strategy
public interface FilterStrategy {
    Operation getOperation();
    <T> Predicate buildPredicate(Root<T> root, CriteriaBuilder cb, SearchRequestDto requestDto);
}
```

> **Rule**: Each implementation has **one single responsibility** — build its specific type of Predicate. No validation, no type conversion inside strategies.

---

### 4. FilterStrategy Implementations

Each class is a `@Component` that implements `FilterStrategy`:

#### `EqualStrategy.java`
```java
@Component
public class EqualStrategy implements FilterStrategy {
    public Operation getOperation() { return Operation.EQUAL; }

    public <T> Predicate buildPredicate(Root<T> root, CriteriaBuilder cb, SearchRequestDto dto) {
        return cb.equal(root.get(dto.getColumn()), dto.getValue());
    }
}
```

#### `LikeStrategy.java`
```java
@Component
public class LikeStrategy implements FilterStrategy {
    public Operation getOperation() { return Operation.LIKE; }

    public <T> Predicate buildPredicate(Root<T> root, CriteriaBuilder cb, SearchRequestDto dto) {
        return cb.like(root.get(dto.getColumn()), "%" + dto.getValue() + "%");
    }
}
```

#### `GreaterThanStrategy.java`
```java
@Component
public class GreaterThanStrategy implements FilterStrategy {
    public Operation getOperation() { return Operation.GREATER_THAN; }

    public <T> Predicate buildPredicate(Root<T> root, CriteriaBuilder cb, SearchRequestDto dto) {
        return cb.greaterThan(root.get(dto.getColumn()), dto.getValue());
    }
}
```

#### `LessThanStrategy.java`
```java
@Component
public class LessThanStrategy implements FilterStrategy {
    public Operation getOperation() { return Operation.LESS_THAN; }

    public <T> Predicate buildPredicate(Root<T> root, CriteriaBuilder cb, SearchRequestDto dto) {
        return cb.lessThan(root.get(dto.getColumn()), dto.getValue());
    }
}
```

#### `BetweenStrategy.java`
```java
// Value format: "minValue,maxValue"
@Component
public class BetweenStrategy implements FilterStrategy {
    public Operation getOperation() { return Operation.BETWEEN; }

    public <T> Predicate buildPredicate(Root<T> root, CriteriaBuilder cb, SearchRequestDto dto) {
        String[] split = dto.getValue().split(",");
        return cb.between(root.get(dto.getColumn()), split[0].trim(), split[1].trim());
    }
}
```

#### `InStrategy.java`
```java
// Value format: "val1,val2,val3"
@Component
public class InStrategy implements FilterStrategy {
    public Operation getOperation() { return Operation.IN; }

    public <T> Predicate buildPredicate(Root<T> root, CriteriaBuilder cb, SearchRequestDto dto) {
        String[] split = dto.getValue().split(",");
        return root.get(dto.getColumn()).in(Arrays.asList(split));
    }
}
```

#### `JoinStrategy.java`
```java
// SearchRequestDto requires: joinTable (relationship name), column (field in joined table), value
@Component
public class JoinStrategy implements FilterStrategy {
    public Operation getOperation() { return Operation.JOIN; }

    public <T> Predicate buildPredicate(Root<T> root, CriteriaBuilder cb, SearchRequestDto dto) {
        // LEFT JOIN to avoid data loss. query.distinct(true) is handled by the Orchestrator.
        return cb.equal(
            root.join(dto.getJoinTable(), JoinType.LEFT).get(dto.getColumn()),
            dto.getValue()
        );
    }
}
```

---

### 5. GlobalOperatorStrategy Interface

```java
// package: service.strategy
public interface GlobalOperatorStrategy {
    GlobalOperator getGlobalOperator();
    Predicate combine(CriteriaBuilder cb, Predicate[] predicates);
}
```

---

### 6. GlobalOperatorStrategy Implementations

#### `AndOperatorStrategy.java`
```java
@Component
public class AndOperatorStrategy implements GlobalOperatorStrategy {
    public GlobalOperator getGlobalOperator() { return GlobalOperator.AND; }
    public Predicate combine(CriteriaBuilder cb, Predicate[] predicates) {
        return cb.and(predicates);
    }
}
```

#### `OrOperatorStrategy.java`
```java
@Component
public class OrOperatorStrategy implements GlobalOperatorStrategy {
    public GlobalOperator getGlobalOperator() { return GlobalOperator.OR; }
    public Predicate combine(CriteriaBuilder cb, Predicate[] predicates) {
        return cb.or(predicates);
    }
}
```

---

### 7. FiltersSpecification Interface

```java
// package: service
public interface FiltersSpecification<T> {
    Specification<T> getSearchSpecification(
        List<SearchRequestDto> searchRequestDtos,
        GlobalOperator globalOperator
    );
}
```

---

### 8. FilterSpecificationImpl — Orchestrator

```java
@Service
public class FilterSpecificationImpl<T> implements FiltersSpecification<T> {

    private final Map<Operation, FilterStrategy> strategyMap;
    private final Map<GlobalOperator, GlobalOperatorStrategy> logicalStrategyMap;

    @Autowired
    public FilterSpecificationImpl(
            List<FilterStrategy> strategies,
            List<GlobalOperatorStrategy> logicalStrategies) {

        this.strategyMap = strategies.stream()
                .collect(Collectors.toMap(FilterStrategy::getOperation, s -> s));

        this.logicalStrategyMap = logicalStrategies.stream()
                .collect(Collectors.toMap(GlobalOperatorStrategy::getGlobalOperator, s -> s));
    }

    @Override
    public Specification<T> getSearchSpecification(
            List<SearchRequestDto> searchRequestDtos,
            GlobalOperator globalOperator) {

        return (@NonNull Root<T> root, @NonNull CriteriaQuery<?> query,
                @NonNull CriteriaBuilder cb) -> {

            // Prevent duplicate rows when JOIN involves a collection (OneToMany, ManyToMany)
            query.distinct(true);

            List<Predicate> predicates = new ArrayList<>();

            for (SearchRequestDto dto : searchRequestDtos) {
                FilterStrategy strategy = strategyMap.get(dto.getOperation());
                if (strategy == null) {
                    throw new IllegalStateException("Unexpected Operation: " + dto.getOperation());
                }
                predicates.add(strategy.buildPredicate(root, cb, dto));
            }

            GlobalOperatorStrategy globalStrategy = logicalStrategyMap.get(globalOperator);
            if (globalStrategy == null) {
                throw new IllegalStateException("Unexpected GlobalOperator: " + globalOperator);
            }

            return globalStrategy.combine(cb, predicates.toArray(new Predicate[0]));
        };
    }
}
```

---

### 9. Repository

```java
public interface YourEntityRepository
        extends JpaRepository<YourEntity, Long>,
                JpaSpecificationExecutor<YourEntity> {

    // Re-declared to attach @EntityGraph, preventing N+1 queries for eager-loaded relationships
    @EntityGraph(attributePaths = {"relationA", "relationB"})
    @NonNull
    List<YourEntity> findAll(@NonNull Specification<YourEntity> spec);
}
```

---

### 10. Controller

```java
@RestController
@RequestMapping("/api/v1/filter")
public class FilterController {

    @Autowired
    private YourEntityRepository repository;

    @Autowired
    private FiltersSpecification<YourEntity> filtersSpecification;

    @PostMapping("/specification")
    public List<YourEntity> getFiltered(@RequestBody RequestDto requestDto) {
        Specification<YourEntity> spec = filtersSpecification.getSearchSpecification(
                requestDto.getSearchRequestDto(),
                requestDto.getGlobalOperator()
        );
        return repository.findAll(spec);
    }
}
```

---

## Example Request JSON

```json
{
  "searchRequestDto": [
    { "column": "name",  "value": "John",         "operation": "LIKE"    },
    { "column": "age",   "value": "20,30",         "operation": "BETWEEN" },
    { "column": "name",  "value": "Math,Physics",  "operation": "IN",
      "joinTable": "subjects"                                              },
    { "column": "name",  "value": "Hanoi",         "operation": "JOIN",
      "joinTable": "address"                                               }
  ],
  "globalOperator": "AND"
}
```

---

## How to Extend — Adding a New Operation

Simply create a new `@Component` class that implements `FilterStrategy`. **No other files need to be modified.**

```java
@Component
public class NotEqualStrategy implements FilterStrategy {
    public Operation getOperation() { return Operation.NOT_EQUAL; }

    public <T> Predicate buildPredicate(Root<T> root, CriteriaBuilder cb, SearchRequestDto dto) {
        return cb.notEqual(root.get(dto.getColumn()), dto.getValue());
    }
}
```

Then add `NOT_EQUAL` to the `Operation` enum. That's it.

---

## Architectural Principles Applied

| Principle | Description |
|---|---|
| **SRP** | Each Strategy only builds one type of Predicate. The Orchestrator only coordinates. |
| **OCP** | Adding a new operation = adding a new class, no existing code is modified. |
| **Strategy Pattern** | `FilterStrategy` and `GlobalOperatorStrategy` allow behavior to be swapped. |
| **Boundary Validation** | Data must be validated at the DTO/Controller layer before entering the service. |
| **Constructor Injection** | No `@Autowired` field injection; dependencies are injected via constructor. |

---

## Future Improvements

- [ ] Add `@Valid` + Bean Validation at the Controller layer
- [ ] Replace `SearchRequestDto.value` with `List<String> values` for BETWEEN and IN operations
- [ ] Add `NOT_EQUAL`, `IS_NULL`, `IS_NOT_NULL` strategies
- [ ] Support nested filters (AND inside OR)
