package com.enigmacamp.ls.stream.productapp.repository;

import com.enigmacamp.ls.stream.productapp.model.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductRepository implements BaseRepository<Product> {
    private final List<Product> products = new ArrayList<>();
    
    @Override
    public void create(Product product){
        products.add(product);
    }

    @Override
    public List<Product> list() {
        return products;
    }

//    cari berdasarkan id dan ambil yang pertama
    @Override
    public Product findByID(String id) {
        return products.stream()
                .filter(product -> product.Id().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void update(Product product) {
        for (int i =0; i < products.size(); i++){
            if(products.get(i).Id().equalsIgnoreCase(product.Id())){
                products.set(i, product);
                return;
            }
        }
    }

    @Override
    public void delete(String id) {
        products.removeIf(product -> product.Id().equalsIgnoreCase(id));
    }
}
