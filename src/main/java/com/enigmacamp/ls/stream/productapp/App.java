package com.enigmacamp.ls.stream.productapp;

import com.enigmacamp.ls.stream.productapp.console.Console;

public class App {
    public static void main(String[] args) {
        Console console = Console.serve();
        console.run();
    }
}
