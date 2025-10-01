package com.enigmacamp.ls.lambda;

import java.util.function.BinaryOperator;

/**
 * Fungsi anonim (tanpa nama).
 * Dibawa sejak Java 8.
 * Membuat kode lebih ringkas, readable, dan mendukung paradigma functional programming.
 * (x,y) -> x+y;
 * Sintaks Lambda
 * parameter -> expression
 * (p1, p2) -> statement;
 * wajib pakai () jika parameter lebih dari 1
 * (p1, p2) -> {statement;}
 */
public class App {
    public static void main(String[] args) {
        Person.say();

        Person orang = new Person();
        orang.walk();

        //anonymous class
        Greeting greet = new Greeting() {
            @Override
            public void say(String name) {
                // println menerima 1 inputan berupa string jadi harus menggunakan "+"
                System.out.println("Cuy ...." + name);
            }
        };
        greet.say("Owi");

        // Menggunakan lambda
        Greeting greet2 = (name) -> System.out.println("Cuy ... I'm Lambda " + name);
        greet2.say("Wowo");

        /*
         * Built-in anonymous
         * Runnable
         * Predicate
         * Comparable
         * */

        //contoh runnable
        Runnable run = () -> {
            System.out.println("run chicken run....!!");
        };
        run.run();



//        calculator

        Calculator tambah = (a, b) -> a + b;
       int hasil = tambah.inputan(7, 1);
        System.out.println("hasil tambah " + hasil);

        Calculator kurang = (a, b) -> a - b;
        System.out.println("hasil kurang " + kurang.inputan(8, 1));

        Calculator bagi = (a, b) -> a / b;
        int hasilBagi = bagi.inputan(8, 2);
        System.out.println("hasil bagi " + hasilBagi);

        Calculator kali = (a, b) -> a * b;
        int hasilKali = kali.inputan(8, 2);
        System.out.println("hasil kali " + hasilKali);



/*
BinaryOperator<T> = functional interface bawaan Java (java.util.function).
BinaryOperator dipakai untuk operasi dengan 2 input & 1 output bertipe sama.
* Generic (T) bikin tipe data fleksibel.
* */
//        BinaryOperator , bisa menggunakan operator matematika + , - , * , \ dll
        BinaryOperator<Integer> add = (a, b) -> a+b;
        System.out.println(add.apply(8, 7));


//        Effectively Final => sebuah final variable di lamda yang tanpa keyword final
        final int y = 8;
        int z = 10; // di lambda otomatis jadi final
        Runnable runer = () -> System.out.println("z : " + z + ", y : "+ y);
       // z = 25; // error karna harus final
//        y = 10;
        runer.run();

    }


}
