package dao;

import models.Product;

import java.util.List;

public interface ProductDao {

    void save(Product product);
    Product findById(Long id);
    List<Product> findAll();
    void update(Long id, String newName);
    void delete(Long id);
}
