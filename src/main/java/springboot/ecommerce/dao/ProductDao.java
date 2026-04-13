package springboot.ecommerce.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import springboot.ecommerce.entity.ProductEntity;
import springboot.ecommerce.repository.ProductRep;

import java.util.List;
import java.util.Optional;

@Service

public class ProductDao {
     @Autowired
    private ProductRep productRep;
     // Add Product
     public  ProductEntity AddProduct(ProductEntity addProduct) {
         return this.productRep.save(addProduct);
     }
     // Delete Product
     public void DeleteProduct(Integer productid) {
         this.productRep.deleteById(productid);
     }

     // Update Product
     public ProductEntity UpdateProduct(ProductEntity updateProduct) {
         return this.productRep.save(updateProduct);
//         Optional<ProductEntity> productEntity = this.productRep.findById(updateProduct.getProductId());
//         if(productEntity.isPresent()) {
//
//             return this.productRep.save(updateProduct);
//         }
//         return null;
     }

     public List<ProductEntity> getAllProduct() {
         return this.productRep.findAll();
     }
    public ProductEntity getProductByBarcode(String barcode) {
        Optional<ProductEntity> o = Optional.ofNullable(this.productRep.findByBarcode(barcode));
        return o.isPresent() ? o.get() : null;
    }


}
