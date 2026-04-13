package springboot.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import springboot.ecommerce.dao.SaleDao;
import springboot.ecommerce.entity.SaleEntity;
import springboot.ecommerce.repository.SaleRep;

import java.util.List;

@RestController
@RequestMapping(path = "/sale")
public class SaleController {
    @Autowired
    private SaleDao saleDao;
    @GetMapping(path = "/get-sales")
    public List<SaleEntity> getSales(){
        return this.saleDao.getSales();
    }
    @GetMapping(path = "/get-sales-byId")
    public List<SaleEntity>  getOrderById(int id) {
        return this.saleDao.getOrderById(id);
    }
}
