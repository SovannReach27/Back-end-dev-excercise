package kh.edu.restfulapi.repository;

import kh.edu.restfulapi.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductsRepository extends JpaRepository<Products , Integer> {


    //SQL
    @Query(
        nativeQuery = true,
            value = """
                    SELECT *
                    FROM m1_products
                    WHERE is_available = ?1 AND quality > ?2
                    """
    )
    List<Products> findAvailableProductsUsingSQL(Boolean isAvailable, Integer quantity);

    @Query("""
            SELECT obj
            FROM Products obj
            WHERE obj.isAvailable = :isAvailable AND obj.quality > :quantity
        """)

    List<Products> findAvailableProductsUsingJPQL(Boolean isAvailable, Integer quantity);
}
