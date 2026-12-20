
package uk.ac.westminster.products_api.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.PhysicalProduct;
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

        save(new DigitalProduct(
                null, "E-book", 9.99, "/dl/1", 4.2));

        save(new PhysicalProduct(
                null, "Mug", 8.50, 0.4, "10x10x12 cm"));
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
    public Product save(Product product) {

        if (product.getId() == null) {
            product.setId(nextId++);
        }

        store.put(product.getId(), product);

        return product;
    }


    @Override
    public void delete(Long id) {
        store.remove(id);
    }


    @Override
    public List<Product> findByName(String name) {
        return store.values().stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }
}
