package springboot.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import springboot.ecommerce.entity.ProductEntity;

public interface ProductRep extends JpaRepository<ProductEntity, Integer> {

    ProductEntity findByBarcode(String barcode);
}
