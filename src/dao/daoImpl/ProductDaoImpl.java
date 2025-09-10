package dao.daoImpl;

import dao.ProductDao;
import dataBase.DataBase;
import models.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductDaoImpl implements ProductDao {
    private final List<Product> products = new ArrayList<>();

    @Override
    public void save(Product product) {
        DataBase.products.add(product);
        System.out.println("Product saved: " + product);
    }

    @Override
    public Product findById(Long id) {
        for (Product p : DataBase.products) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null; // табылбаса null
    }

    @Override
    public List<Product> findAll() {
        return DataBase.products;

    }

    @Override
    public void update(Long id, String newName) {
        Product product = findById(id);
        if (product != null) {
            product.setName(newName);
            System.out.println("Updated product: " + product);
        } else {
            System.out.println("Product not found with id: " + id);
        }
    }

    @Override
    public void delete(Long id) {
        Product product = findById(id);
        if (product != null) {
            DataBase.products.remove(product);
            System.out.println("Deleted product with id: " + id);
        } else {
            System.out.println("Product not found with id: " + id);
        }
    }
}
