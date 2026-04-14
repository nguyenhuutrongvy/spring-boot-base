# Insurance Dynamic Filter

This project implements the dynamic filter architecture described in `skill/dynamic_filter_skill.md` using Spring Boot, JPA `Specification`, and the Strategy pattern.

## Run

```bash
mvn spring-boot:run
```

## Endpoint

`POST /api/v1/filter/specification`

## Example Request

```json
{
  "searchRequestDto": [
    { "column": "productType", "value": "HEALTH", "operation": "EQUAL" },
    { "column": "premium", "value": "100,150", "operation": "BETWEEN" },
    { "column": "city", "value": "Seattle", "operation": "JOIN", "joinTable": "customer" }
  ],
  "globalOperator": "AND"
}
```

Use these fields for direct filtering on `Policy`:

- `policyNumber`
- `productType`
- `status`
- `premium`

Use these joins:

- `customer` with fields `name`, `city`
- `coverages` with field `name`

## Supported Operations

- `EQUAL`
- `LIKE`
- `GREATER_THAN`
- `LESS_THAN`
- `BETWEEN`
- `IN`
- `JOIN`
