package vn.iotstar.springboot3.service;

import vn.iotstar.springboot3.entity.Product;
import java.util.List;

public interface ProductServices {
    void delete(Long id);
    Product get(Long id);
    Product save(Product product);
    List<Product> listAll();
}