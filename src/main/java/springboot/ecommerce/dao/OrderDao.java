package springboot.ecommerce.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import springboot.ecommerce.dto.OrderDto;
import springboot.ecommerce.entity.OrderEntity;
import springboot.ecommerce.repository.OrderRep;

import java.util.List;

@Service
public class OrderDao {
    @Autowired
    private OrderRep orderRep;

    public OrderEntity saveOrder(List<OrderDto> order) {
        Double total = 0.0;
        for (OrderDto o : order) {
            total += o.getTotalPrice();
        }
        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setTotal(total);
        return this.orderRep.save(orderEntity);
    }
    public List<OrderEntity> findAll() {
        return this.orderRep.findAll();
    }
}
