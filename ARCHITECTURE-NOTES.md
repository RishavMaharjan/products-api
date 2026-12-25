## Layer audit

- **A (Controllers do not reference repositories):** Pass — no repository references found in controller layer.
- **B (Services free of HTTP types):** Pass — `ResponseEntity`, `HttpStatus`, and `org.springframework.http` only appear in `GlobalExceptionHandler`.
- **C (Controllers free of business rules):** Pass — `if` matches in `ProductController` are OpenAPI text; domain/repository checks stay in `Product`, `DigitalProduct`, and `InMemoryProductRepository`.
- **D (Centralized exception mapping):** Pass — exceptions are thrown in domain/service code and mapped in `GlobalExceptionHandler` (`@ControllerAdvice`).
- **E (Interface-based repository dependency):** Pass — no external references to `InMemoryProductRepository` outside its own class.
- **F (No manual service/repo `new` or field `@Autowired`):** Pass — zero matches in `src/main/java`.
- **G (No per-request state in Spring beans):** Pass — `ProductController` only injects `private final ProductService productService;` (in-memory `store`/`nextId` in `InMemoryProductRepository` noted).