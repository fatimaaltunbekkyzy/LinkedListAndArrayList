package service;

import models.Product;

import java.util.List;

public interface ProductService {
    void save(Product product);
    Product findById(Long id);
    List<Product> findAll();
    void update(Long id, String newName);
    void delete(Long id);
}
