package org.example.product_practice.service;

import lombok.RequiredArgsConstructor;
import org.example.product_practice.dto.*;
import org.example.product_practice.exception.IllegalQuantityInputException;
import org.example.product_practice.exception.ProductNotFoundException;
import org.example.product_practice.model.Product;
import org.example.product_practice.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;

    public ProductRes register(ProductCreateReq req) {
        Product product = new Product(req.getName(), req.getPrice(), req.getStock());
        return new ProductRes(repository.save(product));
    }

    public ProductRes getProduct(Long id) {
        Product product = repository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));

        return new ProductRes(product);
    }

    public ProductRes update(Long id, ProductUpdateReq req) {
        Product product = repository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));

        if (req.getName() != null && !req.getName().isBlank())
            product.setName(req.getName());
        if (req.getPrice() != null)
            product.setPrice(req.getPrice());
        if (req.getStock() != null)
            product.setStock(req.getStock());


        Product updatedProduct = repository.save(product);
        return new ProductRes(updatedProduct);
    }

    public void delete(Long id) {
        Product product = repository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));

        repository.delete(product);
    }

    public StockRes increaseStock(Long id, StockReq req) {
        Product product = repository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));

        product.setStock(product.getStock() + req.getQuantity());
        return StockRes.builder()
                .stock(repository.save(product).getStock())
                .build();
    }

    public StockRes decreaseStock(Long id, StockReq req) {
        Product product = repository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));

        if (product.getStock() >= req.getQuantity()) {
            product.setStock(product.getStock() - req.getQuantity());
            return StockRes.builder()
                    .stock(repository.save(product).getStock())
                    .build();
        } else {
            throw new IllegalQuantityInputException(product.getStock(), req.getQuantity());
        }
    }

    public List<ProductRes> search(String name, Long minPrice, Long maxPrice) {
        minPrice = (minPrice == null) ? 0 : minPrice;
        maxPrice = (maxPrice == null) ? Long.MAX_VALUE : maxPrice;
        if (name != null && !name.isBlank()) {
            return repository.findByNameContainingAndPriceBetween(name, minPrice, maxPrice).stream()
                    .map(ProductRes::new)
                    .collect(Collectors.toList());
        } else {
            return repository.findByPriceBetween(minPrice, maxPrice).stream()
                    .map(ProductRes::new)
                    .collect(Collectors.toList());
        }
    }
}
