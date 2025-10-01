package com.enigmacamp.ls.stream;

import java.util.stream.Stream;

public class StreamBuilder {
    public static void main(String[] args) {
        // Stream Builder

        Stream.Builder<String> names = Stream.builder();
        // isi names builder
        names.accept("Orc");
        names.accept("elf");
        names.accept("human");
        names.add("Raja").add("Ratu").add("Putri");

        Stream<String> nameStream = names.build();

        // Output
        nameStream.forEach(System.out::println);
    }
}
