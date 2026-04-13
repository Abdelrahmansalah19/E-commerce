package springboot.ecommerce.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name ="sales")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SaleEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sale_id")
    private int saleId;
    @Column(name = "order_id")
    private int orderId;
    @Column(name = "product_id")
    private int productId;

    @JsonManagedReference
     @OneToOne
     @JoinColumn(name = "product_id" , insertable = false, updatable = false)
    private ProductEntity productEntity;

    @JsonManagedReference
    @OneToOne
    @JoinColumn(name = "order_id" , insertable = false, updatable = false)
    private OrderEntity orderEntity;



}
