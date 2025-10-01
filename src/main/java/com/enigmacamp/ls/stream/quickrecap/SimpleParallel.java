package com.enigmacamp.ls.stream.quickrecap;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SimpleParallel {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);

        System.out.println("Sequential....");
        numbers.stream()
                .map(n -> expensiveCalculator(n))
                .forEach(System.out::println);


        System.out.println("Parallel....");
        List<Double> results = numbers.parallelStream()
                .map(n -> expensiveCalculator(n))
                .collect(Collectors.toList()); // menjaga urutan dari data asli

        System.out.println(results);

    }

    private static double expensiveCalculator(int n){
//        simulate for heavy computation
        double result = 0;
        for (int i=0; i<1000000; i++){
            result += Math.sin(n *i) * Math.cos(n*i);
        }
        return result;
    }
}
