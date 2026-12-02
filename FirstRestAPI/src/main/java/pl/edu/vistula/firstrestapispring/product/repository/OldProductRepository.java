package pl.edu.vistula.firstrestapispring.product.repository;

import pl.edu.vistula.firstrestapispring.product.domain.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class OldProductRepository {
    protected final Map<Long, Product> map = new HashMap<>();
    protected long counter = 1;

    public Product save(Product product) {
        setId(product);
        return product;
    }

    private Product setId(Product product) {
        if (product.getId() != null) {
            map.put(product.getId(), product);
        } else {
            product.setId(counter);
            map.put(counter, product);
            counter++;
        }

        return product;
    }

    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(map.get(id));
    }

    public List<Product> findAll() {
        return new ArrayList<>(map.values());
    }

    public void deleteById(Long id) {
        map.remove(id);
    }
}
