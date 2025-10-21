package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProducktRepo {
    private List<Product> products = new ArrayList<>();
    public void addProduct(Product product){
        products.add(product);
    }
    public void remove(String productId) {
        products.removeIf(product -> product.id().equals(productId));
    }

    public Optional<Product> getSingle(String productId) {
        return products.stream()
                .filter(product -> product.id().equals(productId))
                .findFirst();
    }

    public List<Product> getAll() {
        return new ArrayList<>(products);
    }

    public void updateStock(String productId, int newStock) {
        Optional<Product> oldProductOpt = getSingle(productId);
        if (oldProductOpt.isEmpty()) {
            return;
        }
        Product oldProduct = oldProductOpt.get();
        remove(productId);

        Product updatedProduct = new Product(
                oldProduct.id(),
                oldProduct.name(),
                oldProduct.price(),
                newStock
        );
        addProduct(updatedProduct);
    }
}


