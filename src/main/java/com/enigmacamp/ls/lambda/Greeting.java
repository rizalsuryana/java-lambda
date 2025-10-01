package com.enigmacamp.ls.lambda;

/*
* Untuk membuat atau register anonymous
* minimal ada 1 method, dan biasanya memang hanya 1 method saja
* anotasi --> di materi spring akan di bahas lebih detail*/

@FunctionalInterface
public interface Greeting {
     void say(String name);
}




