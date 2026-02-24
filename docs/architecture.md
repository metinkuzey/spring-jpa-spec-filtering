# Architecture Notes

- `application`: use-case contracts, query service, business validation.
- `domain`: product model and domain enum.
- `infrastructure`: JPA repository and startup seed data.
- `web`: REST API, response DTOs and exception mapping.

Filtering is implemented with reusable JPA `Specification` blocks and composed in a single place.
