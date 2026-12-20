
package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {


    private final ProductRepository repository;


    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }


    public List<Product> getAllProducts() {
        return repository.findAll();
    }


    public Product addProduct(Product product) {
        return repository.save(product);
    }


    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }


    public void deleteProduct(Long id) {
        repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        repository.delete(id);
    }

    // Finds products by name.
    public List<Product> findByName(String name) {
        return repository.findByName(name);
    }

    // Returns summaries of all products.
    public List<String> getAllSummaries() {
        List<String> summaries = new ArrayList<>();

        for (Product p : repository.findAll()) {
            summaries.add(p.getSummary());
        }

        return summaries;
    }
}
