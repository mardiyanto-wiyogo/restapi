package com.mw.restapi.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.mw.restapi.dto.ProductRequest;
import com.mw.restapi.dto.ProductResponse;
import com.mw.restapi.entity.Product;
import com.mw.restapi.exception.ProductNotFoundException;
import com.mw.restapi.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public ProductResponse create(ProductRequest request) {
        Product product = Product.builder()
            .name(request.name())
            .price(request.price())
            .stock(request.stock())
            .build();

        @SuppressWarnings("null")
        Product saved = repository.save(product);

        return new ProductResponse(
            saved.getId(),
            saved.getName(),
            saved.getPrice(),
            saved.getStock());
    }

    public List<ProductResponse> getAll() {
        return repository.findAll()
            .stream()
            .map(p -> new ProductResponse(
                p.getId(),
                p.getName(),
                p.getPrice(),
                p.getStock()))
            .toList();
    }

    public ProductResponse getById(long id) {
        Product p = repository.findById(id)
            .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
        
        return new ProductResponse(
            p.getId(),
            p.getName(),
            p.getPrice(),
            p.getStock());
    }

    public ProductResponse update(long id, ProductRequest request) {
        Product p = repository.findById(id)
            .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));

        p.setName(request.name());
        p.setPrice(request.price());
        p.setStock(request.stock());

        Product saved = repository.save(p);
        return new ProductResponse(
            saved.getId(),
            saved.getName(),
            saved.getPrice(),
            saved.getStock());
    }

    public void delete(long id) {
        if (!repository.existsById(id)) {
            throw new ProductNotFoundException("Product not found with id: " + id);
        }
        repository.deleteById(id);
    }

    public Page<Product> searchProducts(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repository.findByNameContainingIgnoreCase(keyword, pageable);
    }
}
