package kh.edu.restfulapi.repository;

import kh.edu.restfulapi.model.Products;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class ProductRepositoryTest {

    @Autowired
    private ProductsRepository productsRepository;

    @Test
    void testFindAvailableProductsUsingSQL(){
        List<Products> products = productsRepository.findAvailableProductsUsingSQL(true, 1);
        products.forEach(products1 -> {
                    IO.println("Found product: " + products1.getCode() + " - " + products1.getName());
                });
    }

    @Test
    void testFindAvailableProductsUsingJPQL(){
        List<Products> products = productsRepository.findAvailableProductsUsingJPQL(true, 1);
        products.forEach(products1 -> {
            IO.println("Found product: " + products1.getCode() + " - " + products1.getName());
        });
    }
}
