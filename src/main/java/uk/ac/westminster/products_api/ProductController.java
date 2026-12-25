package uk.ac.westminster.products_api;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Operation(
            summary = "Get a product by ID",
            description = "Returns one product. Responds 404 Not Found if no product has this id."
    )
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @Operation(
            summary = "Create a new product",
            description = "Creates a product and returns it in the in-memory store. Responds 400 Bad Request if validation fails."
    )
    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    @Operation(
            summary = "Delete a product by ID",
            description = "Deletes the product with this id. Responds 404 Not Found if no product has this id."
    )
    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

    @Operation(
            summary = "Search products by name",
            description = "Returns matching products for the given name query parameter."
    )
    @GetMapping("/products/search")
    public List<Product> search(@RequestParam String name) {
        return productService.findByName(name);
    }

    @Operation(
            summary = "Get product summaries",
            description = "Returns a summary string for every product in the catalogue."
    )
    @GetMapping("/products/summaries")
    public List<String> getSummaries() {
        return productService.getAllSummaries();
    }
}