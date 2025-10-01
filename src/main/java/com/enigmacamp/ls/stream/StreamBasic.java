package com.enigmacamp.ls.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamBasic {
    public static void main(String[] args) {
/*
*       API sejak Java 8 untuk memproses data (List, Set, Array, dll) secara declarative.
        Tidak menyimpan data, hanya view terhadap sumber.
        Mendukung pipeline operasi (filter, map, sort, dll).
        Sifat: lazy (jalan kalau ada terminal ops), once-use (sekali pakai), functional style (pakai lambda).
* */
        // Basic stream
        Stream<String> stream1 = Stream.of("enigma camp", "java");
        Stream<String> stream2 = Stream.of("Camp Jakarta");
//        Jika data yang dialirkan null
//        Stream<String> stream3 = Stream.of(null); // error
        Stream<String> stream4 = Stream.empty();
        System.out.println(stream1);

        // kalau misalkan mau echanced loop harus di asign dulu ke array / list
        // Run stream
        stream1.forEach(System.out::println);
        //cuman bisa dipakai 1
        // apabila di asign nilai baru, maka dia menciptakan aliran baru != aliran yang sama
        stream1 = Stream.of("Isi ulang");
        stream1.forEach(System.out::println);

        stream2.forEach(System.out::println);
//        stream3.forEach(System.out::println);
        stream4.forEach(System.out::println);


//        Stream dari array / List
        List<String> listToStream = Arrays.asList("Ka Mega", "Ka Aisyah", "Ka Tasya", "Ka Syifa");
//        Jadikan stream
        Stream<String> nameStream = listToStream.stream();
        nameStream.forEach(System.out::println);







    }
}
