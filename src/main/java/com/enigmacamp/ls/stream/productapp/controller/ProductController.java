package com.enigmacamp.ls.stream.productapp.controller;

import com.enigmacamp.ls.stream.productapp.model.Product;
import com.enigmacamp.ls.stream.productapp.service.ProductService;

import java.util.Scanner;

public class ProductController {
    private final ProductService productService;
    private final Scanner scanner = new Scanner(System.in);

    //constructor
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    public void showMenu(){
        while (true) {
            System.out.println("====== PRODUCT PAGE ======");
            System.out.println("1. Tambah Product");
            System.out.println("2. Lihat Product");
            System.out.println("3. Detail Product");
            System.out.println("4. Update Product");
            System.out.println("5. Hapus Product");
            System.out.println("6. Menu Utama");
            System.out.println("Pilih (1-6)\t: ");

            int pilihMenu = Integer.parseInt(scanner.nextLine());
            switch (pilihMenu){
                case 1 -> createHandler();
                case 2 -> listHandler();
                case 6 -> {
                    System.out.println("Keluar dari aplikasi... ");
                    return;
                }
                default -> System.out.println("Pilih nomor (1-6)");
            }
        }
    }


    // add product handler
    private void createHandler(){
        System.out.println("===[Tambah Data Product]===");
        System.out.println("Kode : ");
        String ID = scanner.nextLine();
        System.out.println("Nama Product : ");
        String name = scanner.nextLine();
        System.out.println("Harga product : ");
        double price = Double.parseDouble(scanner.nextLine());
        System.out.println("Product Kategori : ");
        String category = scanner.nextLine();
        // asing
        Product product = new Product(ID, name, price, category);
        productService.createNewProduct(product);
    }

    // List all product handler
    private void listHandler(){
        productService.findAllProduct().forEach(System.out::println);
    }
}
