package com.enigmacamp.ls.stream.productapp.service;

import com.enigmacamp.ls.stream.productapp.model.Product;
import com.enigmacamp.ls.stream.productapp.repository.ProductRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // implementasikan create yang sudah dibuat di repository product
    public void createNewProduct(Product product){
        productRepository.create(product);
    }

    // implementasikan findAl dari repository
    public List<Product> findAllProduct(){
        return productRepository.list();
    }

    //    Stream
//    find product byName
    public Optional<Product> findByName(String name){
        return productRepository.list().stream()
                .filter(product -> product.name().equalsIgnoreCase(name))
                .findFirst(); // ambil yang paling pertama
    }


//    cari berdasarkan category kemudian di sort
    public List<Product> findByCategory(String category){
        return productRepository.list().stream()
                .filter(product -> product.category().equalsIgnoreCase(category))
                .sorted()
                .collect(Collectors.toList());
    }
}
