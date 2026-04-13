package springboot.ecommerce.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "orders")
@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private int orderId;
    @Column(name = "total")
    private Double  total;

    @JsonBackReference
    @OneToOne(mappedBy = "orderEntity")
    @JoinColumn(name = "order_id" , insertable = false, updatable = false)
    private SaleEntity saleEntity;
}
