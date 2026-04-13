package springboot.ecommerce.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import springboot.ecommerce.dto.OrderDto;
import springboot.ecommerce.entity.OrderEntity;
import springboot.ecommerce.entity.SaleEntity;
import springboot.ecommerce.repository.SaleRep;

import java.util.List;

@Service

public class SaleDao {
    @Autowired
    private SaleRep saleRep;
    private OrderDao orderDao;

    public SaleDao(OrderDao orderDao) {
        this.orderDao = orderDao;
    }

    public OrderEntity saveSale(List<OrderDto> order) {

        if (order.size() == 0)
            return null;
        OrderEntity ord = this.orderDao.saveOrder(order);
        order.forEach(o -> {
            SaleEntity sale = new SaleEntity();
            sale.setOrderId(ord.getOrderId());
            sale.setProductId(o.getOrderId());
            this.saleRep.save(sale);
        });

        return ord;


    }
    public List<SaleEntity> getSales(){
        return this.saleRep.findAll();
    }

    public List<SaleEntity>  getOrderById(int id) {
        return this.saleRep.findAllByOrderId(id);
    }
}
