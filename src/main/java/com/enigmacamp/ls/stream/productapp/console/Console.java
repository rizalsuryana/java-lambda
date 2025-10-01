package com.enigmacamp.ls.stream.productapp.console;

import com.enigmacamp.ls.stream.productapp.controller.ProductController;
import com.enigmacamp.ls.stream.productapp.repository.ProductRepository;
import com.enigmacamp.ls.stream.productapp.service.ProductService;
import com.enigmacamp.ls.stream.productapp.service.UserService;

import java.util.Scanner;

public class Console {
    private final ProductService productService;
    private final UserService userService;

    public Console(ProductService productService, UserService userService) {
        this.productService = productService;
        this.userService = userService;
    }

    public void run(){
        Scanner scanner = new Scanner(System.in);
        while (true){
            System.out.println("+-+-+[PRODUCT APP]+-+-+");
            System.out.println("| 1. Product Page      |");
            System.out.println("| 2. User Page         |");
            System.out.println("| 3. Exit              |");
            System.out.print("Pilih menu (1-3): ");

            int pilihMenu = scanner.nextInt();
            scanner.nextLine();

            switch (pilihMenu){
                case 1 -> new ProductController(productService).showMenu();
                case 3 -> {
                    System.out.println("Keluar aplikasi ....");
                    return;
                }
                default -> System.out.println("Plih menu yang benar (1-3)");
            }
        }
    }

    public static Console serve(){
        //repo
        ProductRepository productRepository = new ProductRepository();
        //service
        ProductService productService = new ProductService(productRepository);
        //user
        UserService userService = new UserService();
        //transaction
        return  new Console(productService, userService);
    }
}
