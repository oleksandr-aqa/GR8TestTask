## Additional Test Cases

- Verify that default `page` value is 1
- Verify maximum allowed `per_page` (200) and behavior when over limit.
- Verify API behavior with empty query parameter.
- Verify API behavior with special characters or very long query strings.
- Verify optional fields (`longitude`, `latitude`, `phone`,`address_1`... etc) for completeness and null handling.
- Verify error handling for invalid parameter types.