package com.enigmacamp.ls.stream.quickrecap;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class IntermediateOperation {
    public static void main(String[] args) {
        //filter()
        List<Integer> numbers = Arrays.asList(11, 22, 33, 44, 55, 66, 77, 88);

        // forEcah --> Langsung jalan tanpa perlu kita simpan di variable : numbers.stream().forEach()
        numbers.stream().filter(number -> number %2 == 1).forEach(System.out::println);

        // collect --> harus disimpan dulu di variable
        // collect -> toList, toArray, dst...
        List<Integer> oddNumber = numbers.stream()
                .filter(num -> num%2==1)
                .collect(Collectors.toList());

        System.out.println(oddNumber);



//        Langsung jalanin (harus ada terminal operator , forEach, toString, collect)
        // String
//        pararel() -> dijalankan tidak berurutan (acak) dan tidak 1, 1
        // jadi lebih cepat ketika memproses banyak data. (optimasi)
        List<String> names = Arrays.asList("Jutioon", "Abiel", "Isaruuh", "Syifa", "Ahmad");
        names.stream().filter(name -> name.length() > 6)
                .forEach(System.out::println);

//        pararel data di acak tapi lebih cepat, (dibagi tugas yang selesai duluan)
        System.out.println(" (Acak) -------- Pararel ");
//        names.parallelStream() // bisa gini juga
        names.stream().parallel() //parallel
//                .sequential() // untuk mengembalikan ke default != parallel lagi.
                .filter(number -> {
            System.out.println("paparel > 5: " + number);
            return number.length()>5;
        }).forEach(System.out::println);

//        Non pararel, di proses terurut tapi tidak cepat untukd ata yang banyak
        System.out.println("(Terurut)--------- Non-Pararel ");
        names.stream() //pararel
                .filter(number -> {
                    System.out.println("Non-pararel > 5: " + number);
                    return number.length()>5;
                }).forEach(System.out::println);

        //diawali huruf A
        System.out.println("A team : ");
        names.stream()
                .filter(name -> name.startsWith("A"))
                .forEach(System.out::println);
    }



}
