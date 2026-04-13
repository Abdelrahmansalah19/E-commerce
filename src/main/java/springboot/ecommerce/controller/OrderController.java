package springboot.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import springboot.ecommerce.dao.OrderDao;
import springboot.ecommerce.dao.SaleDao;
import springboot.ecommerce.dto.OrderDto;
import springboot.ecommerce.entity.OrderEntity;
import springboot.ecommerce.repository.OrderRep;

import java.util.List;

@RestController
@RequestMapping(path = "/order")
public class OrderController {
    @Autowired
    private OrderDao orderDao;

    @Autowired
    private SaleDao saleDao;


    @PostMapping(path = "/save-order")
    public OrderEntity saveOrder(@RequestBody List<OrderDto> order) {
        return this.saleDao.saveSale(order);
    }
    @GetMapping(path = "/get-All-user")
    public List<OrderEntity> findAll() {
        return this.orderDao.findAll();
    }
}
