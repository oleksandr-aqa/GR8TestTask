## Thoughts on automating "List Breweries" endpoint

**Endpoint:** `GET /v1/breweries`

---

## General approach

Automation for this endpoint is based on parameterized API tests.

How tests are structured:

- Request building and response checks are implemented once and reused
- Test data is located in JSON files to keep scenarios readable
- New scenarios can be added by extending test data, without duplicating logic

The endpoint supports **11 optional query parameters**, which makes exhaustive testing non-practical.  
Therefore, a **pairwise testing approach** would be used.

This allows:

- Validating each parameter on its own
- Covering the most important parameter combinations
- Keeping the test suite at a reasonable size
  (This gives coverage for individual parameters and their most relevant combinations, while keeping the overall test
  suite manageable)

---

## Parameter grouping

To simplify test design, parameters would be grouped logically:

### Filtering parameters

- `by_city`
- `by_country`
- `by_name`
- `by_state`
- `by_postal`
- `by_type`

### Pagination and sorting

- `page`
- `per_page`
- `sort`

### Special parameters

- `by_dist`
- `by_ids`
---

## Example test scenarios

- Single filter validation (e.g. `by_city`, `by_name`)
- Filter combined with pagination (`by_city` + `per_page`)
- Filter combined with sorting (`by_name` + `sort`)
- Multiple filters together (`by_state` + `by_postal`)
- Pagination consistency (`page = 1` vs `page = 2`)
- Special cases:
    - distance-based sorting (`by_dist`)
    - ID-based filtering (`by_ids`)
- Boundary and negative checks:
    - `per_page = 200`
    - invalid parameter values or formats
      I wouldn’t try to test every possible filter combination — just representative and meaningful ones.

---

## Assertions and checks

Each test would include the following checks:

- HTTP status code verification
- Response schema validation
- Required fields presence checks
- Correct filtering logic (returned breweries match request filters)
- Pagination consistency (no duplicate entities across pages)

---

## Scope and effort

Rough estimate for implementing automated tests for the `GET /v1/breweries` endpoint:

- Test design and analysis: ~3–4 hours
- Test framework setup and basic utilities: ~3-5 hours
- Test data preparation and parameter combinations: ~2–3 hours
- Core test implementation: ~3–4 hours
- Review, stabilization, and minor refactoring: ~4 hours

Overall, this is expected to take around **2–3 working days**, depending on API stability and the amount of edge cases
discovered during implementation.
