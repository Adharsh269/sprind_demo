package com.tobi.SpringDemo.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;
import com.tobi.SpringDemo.model.Product;

@Service
public class ProductService {

    List<Product> product = new ArrayList<>(Arrays.asList(new Product(101, "Rice Bag", 1225), 
                                            new Product(102, "Iphone", 12500)));

    public List<Product> getProducts() {
        return product;
    }

    public Product getProductById(int p_id) {
        return product.stream()
                .filter(p -> p.getP_id() == p_id)
                .findFirst().get();
    }

    public void addProduct(Product prod) {
        product.add(prod);
    }

    public void updateProduct(Product prod) {
        int index = 0;
        for(int i = 0; i < product.size(); i++) {
            if(product.get(i).getP_id() == prod.getP_id()) index = i;
        }
        product.set(index, prod);
    }

    public void deleteProduct(int p_id) {
        for(int i = 0; i < product.size(); i++) {
            if(product.get(i).getP_id() == p_id) {
                product.remove(i);
            }
        }
    }
}
