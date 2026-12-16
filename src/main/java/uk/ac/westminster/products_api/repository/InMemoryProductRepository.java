package uk.ac.westminster.products_api.repository;
import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;


@Repository
public class InMemoryProductRepository implements ProductRepository {
    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;

    public InMemoryProductRepository() {
        save(new Product(null, "Laptop", 999.99) {
            @Override
            public String getSummary() {
                return "";
            }
        });
        save(new Product(null, "Mouse", 29.99) {
            @Override
            public String getSummary() {
                return "";
            }
        });
        save(new Product(null, "Keyboard", 79.99) {
            @Override
            public String getSummary() {
                return "";
            }
        });
    }

    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(nextId);
            nextId++;
        }
        store.put(product.getId(), product);
        return product;
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }
}