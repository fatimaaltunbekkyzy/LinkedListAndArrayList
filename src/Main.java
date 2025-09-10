import dao.ProductDao;
import dao.daoImpl.ProductDaoImpl;
import models.Product;
import service.ProductService;
import service.serviceImpl.ProductServiceImpl;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ProductDao productDao = new ProductDaoImpl(); // ArrayList колдонулат
        ProductService productService = new ProductServiceImpl(productDao);

        // CREATE
        productService.save(new Product(1L, "iPhone", 1200));
        productService.save(new Product(2L, "Samsung", 900));
        productService.save(new Product(3L, "Xiaomi", 500));

        // READ ALL
        System.out.println("Бардык продуктылар: " + productService.findAll());

        // READ ONE
        System.out.println("ID=2 продукт: " + productService.findById(2L));

        // UPDATE
        productService.update(2L, "Smartphone");
        System.out.println("Жаңылангандан кийин: " + productService.findAll());

        // DELETE
        productService.delete(1L);
        System.out.println("Өчүрүлгөндөн кийин: " + productService.findAll());
    }
    }
