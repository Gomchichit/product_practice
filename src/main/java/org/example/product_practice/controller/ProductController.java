package org.example.product_practice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.product_practice.dto.*;
import org.example.product_practice.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductRes register(
            @RequestBody @Valid ProductCreateReq req
    ) {
        return service.register(req);
    }

    @GetMapping("/{id}")
    public ProductRes getProduct(@PathVariable Long id) {
        return service.getProduct(id);
    }

    @PutMapping("/{id}")
    public ProductRes update(
            @PathVariable Long id,
            @RequestBody @Valid ProductUpdateReq req
    ) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @PutMapping("/{id}/stock/increase")
    public StockRes increaseStock(
            @PathVariable Long id,
            @RequestBody @Valid StockReq req
    ) {
        return service.increaseStock(id, req);
    }

    @PutMapping("/{id}/stock/decrease")
    public StockRes decreaseStock(
            @PathVariable Long id,
            @RequestBody @Valid StockReq req
    ) {
        return service.decreaseStock(id, req);
    }

    @GetMapping
    public List<ProductRes> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Long minPrice,
            @RequestParam(required = false) Long maxPrice
    ) {
        return service.search(name, minPrice, maxPrice);
    }

    @GetMapping("/{id}/stock/history")
    public List<StockHistoryRes> getStockHistories(@PathVariable Long id) {
        return service.getStockHistories(id);
    }
}
