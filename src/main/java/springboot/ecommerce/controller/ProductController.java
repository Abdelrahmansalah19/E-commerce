package springboot.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import springboot.ecommerce.dao.ProductDao;
import springboot.ecommerce.entity.ProductEntity;
import springboot.ecommerce.repository.ProductRep;

import java.util.List;

@RestController
@RequestMapping(path = "/product")
public class ProductController {
    @Autowired
   private ProductDao productDao;
   @PostMapping(path = "/add-product")
    public ProductEntity AddProduct(@RequestBody ProductEntity addproduct) {
        return this.productDao.AddProduct(addproduct);
    }
    @GetMapping("/delete-product")
        public String DeleteProduct(@RequestParam  Integer productId) {
        this.productDao.DeleteProduct(productId);
        return "Product Deleted";
    }
     @PostMapping(path = "/update-product")
    public  ProductEntity updateProduct(@RequestBody ProductEntity updateProduct) {
        return this.productDao.UpdateProduct(updateProduct);
    }
    @GetMapping(path = "/get-all-user")
    public List<ProductEntity> getAllProduct() {
    return this.productDao.getAllProduct();
   }

    @GetMapping("/get-by-barcode")
    public ProductEntity getProductByBarcode(@RequestParam String barcode) {
        return this.productDao.getProductByBarcode(barcode);
    }


}
