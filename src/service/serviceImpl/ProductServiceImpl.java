package service.serviceImpl;
import dao.ProductDao;
import models.Product;
import service.ProductService;

import java.util.List;

public class ProductServiceImpl implements ProductService {
    private final ProductDao productDao;

    public ProductServiceImpl(ProductDao productDao) {
        this.productDao = productDao;
    }

    @Override
    public void save(Product product) {
productDao.save(product);
    }

    @Override
    public Product findById(Long id) {
       return productDao.findById(id);
    }

    @Override
    public List<Product> findAll(){
        return productDao.findAll();
    }

    @Override
    public void update(Long id, String newName) {
productDao.update(id,newName);
    }

    @Override
    public void delete(Long id) {
productDao.delete(id);
    }
}
