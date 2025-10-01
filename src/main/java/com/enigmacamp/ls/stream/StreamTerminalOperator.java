package com.enigmacamp.ls.stream;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class StreamTerminalOperator {
    public static void main(String[] args) {
        /*
        * forEach
        * collection
        * reduce
        * min
        * anyMatch
        * ... etc
        * */

        // reduce -> salah satunya bisa untuk penjumlahan
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8);
        Optional<Integer>  addReduceNumber = numbers.stream()
                .reduce(Integer::sum);
        System.out.println("Total : " + addReduceNumber);
        System.out.println("ifPresent");
//        ifPresent --> akan langsung menampilkan value jika ada nilainya
        addReduceNumber.ifPresent(sum -> System.out.println("Total : " + sum));


        Optional<Integer> multyplyReducerNumber = numbers.stream()
                .reduce((a, b) -> a * b);
        System.out.println("Total : " + multyplyReducerNumber);
        System.out.println("ifPresent");
//        ifPresent --> akan langsung menampilkan value jika ada nilainya
        multyplyReducerNumber.ifPresent(sum -> System.out.println("Total : " + sum));

//        nilai terkecil (min) | terbesar (max)
        Optional<Integer>  minNumber = numbers.stream().min(Comparator.naturalOrder());
        System.out.println("Total : " + minNumber);
        System.out.println("ifPresent");
//        ifPresent --> akan langsung menampilkan value jika ada nilainya
        minNumber.ifPresent(sum -> System.out.println("Total : " + sum));


    }
}
