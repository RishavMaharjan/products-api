## Layer audit

- **A (Controllers do not reference repositories):** Pass — no repository references found in controller layer.
- **B (Services free of HTTP types):** Pass — `ResponseEntity`, `HttpStatus`, and `org.springframework.http` only appear in `GlobalExceptionHandler`.
- **C (Controllers free of business rules):** Pass — `if` matches in `ProductController` are OpenAPI text; domain/repository checks stay in `Product`, `DigitalProduct`, and `InMemoryProductRepository`.
- **D (Centralized exception mapping):** Pass — exceptions are thrown in domain/service code and mapped in `GlobalExceptionHandler` (`@ControllerAdvice`).
- **E (Interface-based repository dependency):** Pass — no external references to `InMemoryProductRepository` outside its own class.
- **F (No manual service/repo `new` or field `@Autowired`):** Pass — zero matches in `src/main/java`.
- **G (No per-request state in Spring beans):** Pass — `ProductController` only injects `private final ProductService productService;` (in-memory `store`/`nextId` in `InMemoryProductRepository` noted).


## Sequence diagram trace (POST /products)

| # | Arrow | From | To | Label |
| :--- | :--- | :--- | :--- | :--- |
| 1 | Call | Client | `ProductController` | `POST /products {name, price}` |
| 2 | Call | `ProductController` | `ProductService` | `addProduct(product)` |
| 3 | Call | `ProductService` | `ProductRepository` | `save(product)` |
| 4 | Return | `ProductRepository` | `ProductService` | `savedProduct` (with assigned `id`) |
| 5 | Return | `ProductService` | `ProductController` | `savedProduct` |
| 6 | Return | `ProductController` | Client | `201 Created {id, name, price}` |

## Architecture rationale

### 1. Name the architecture
The application uses a three-layer architecture under `uk.ac.westminster.products_api`: `ProductController` handles HTTP requests and OpenAPI annotations, `ProductService` coordinates business rules, and `InMemoryProductRepository` manages persistence behind `ProductRepository`, paired with `GlobalExceptionHandler` for error responses.

### 2. Justify with a quality
Constructor-based Dependency Injection and the Repository pattern support low coupling and high cohesion. Because `ProductService` depends on the `ProductRepository` interface rather than a concrete store, persistence details stay isolated while each class retains a single responsibility.

### 3. Show the evidence
This boundary separation is documented in `ARCHITECTURE-NOTES.md`, `docs/diagrams/post-sequence-0.png`, `docs/images/swagger-get-by-id.png`, and verified by `ProductServiceTest` and `InMemoryProductRepositoryTest` in the 18 passing Maven tests.

### 4. State the trade-off
Using `InMemoryProductRepository` keeps setup simple for object-oriented design, but data is lost on restart and cannot scale horizontally across instances. Switching to a relational database would require a new repository implementation, configuration, and integration tests.

## Coursework self-audit (LO1–LO5)

| LO | Check | Status | Evidence / Location |
| :--- | :--- | :--- | :--- |
| **LO1** | Private fields + validation, abstract parent & subclasses, polymorphism, interface | Not sure | `src/main/java/uk/ac/westminster/products_api/` (`Product`, `DigitalProduct`, `Discountable`) — verify parent-list polymorphism usage |
| **LO2** | Status codes (`200`, `201`, `204`, `404`), `@RestControllerAdvice` / advice handler, constructor injection | Done | `ProductController.java`, `GlobalExceptionHandler` (Activity 2 audit passed) |
| **LO3** | 3 layers with no violations, repository interface, ≥5 tests, ≥15 tests incl. Mockito & `@WebMvcTest` | Not sure | `ARCHITECTURE-NOTES.md` (`## Layer audit`), `ProductServiceTest`, `InMemoryProductRepositoryTest` — confirm `@WebMvcTest` slice coverage |
| **LO4** | Architecture rationale + trade-off, `TESTING-NOTES.md`, sustainability & ethics notes | Missing | `ARCHITECTURE-NOTES.md` (`## Architecture rationale`), `TESTING-NOTES.md` — sustainability & ethics points not added yet |
| **LO5** | Updated class diagram, sequence diagram, Swagger PNGs, meaningful commits, AI-use notes | Done | `docs/diagrams/class-diagram-0.png`, `docs/diagrams/post-sequence-0.png`, `docs/images/swagger-*.png`, commit `d1e4094` (AI-use note to paste into report) |

## Still to do

- **Draft sustainability & ethics notes for the report (LO4)** — Target: **2026-12-28**
- **Confirm `@WebMvcTest` controller slice test meets T10b requirement (LO3)** — Target: **2026-12-30**
- **Verify LO1 polymorphism/validation & add AI-use disclosure to report (LO1, LO5)** — Target: **2027-01-02**