package springboot.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import springboot.ecommerce.entity.SaleEntity;

import java.util.List;

public interface SaleRep extends JpaRepository<SaleEntity, Integer> {
    List<SaleEntity> findAllByOrderId(int id);
}
