package com.enigmacamp.ls.stream;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamOperator {
    public static void main(String[] args) {
        List<Number> numbers = List.of(1, 2, 3, 4, 5, 6, 7);

        // bagaimana hanya menampilkan angka ganjil ?
        // traditional ( sebelum masuk ke stream

        // TODO :
        // 1. Lakukan looping terlebih dahulu
        // 2. Lakukan kondisi hanya menampilkan angka ganjil
        // 3. Store hasil konidisi untuk ditampilkan
        // 4. Tampilkan hasil


        List<Number> oddNumber = new ArrayList<>();
        for (Number number : numbers) {
//            int numburs = (int) number;
            if (number.intValue() % 2 == 1) {
                oddNumber.add(number);
            }
        }
        System.out.println("traditional :");
        System.out.println(oddNumber);

        // Ubah stream
        System.out.println("Stream Operation : ");
        Stream<Number> oddNumberStream = numbers.stream();
        Stream<Number> numFilter = oddNumberStream.filter(number -> number.intValue() % 2 == 1);
//        numFilter.forEach(System.out::println);
//        ------
        List<Number> collectionNumber = numFilter.collect(Collectors.toList());
//        System.out.println(collectionNumber);

        System.out.println(" Stream Operator With Pipeline");
//      SOURCE -> INTERMEDIATE OPS -> TERMINAL OPS = RESULT
        List<Number> oddNumberStreams = numbers.stream()
                .filter(number -> number.intValue() % 2 == 1)
                .collect(Collectors.toList());
        System.out.println(oddNumberStreams);


//        Terminal Ops

//Intermediate Operations = operasi perantara dalam Java Stream API.
//Hasil dari operasi ini masih berupa Stream, jadi bisa di-chaining (disambung dengan operasi lain).
//Eksekusinya lazy (malas) → artinya, meski kita tulis filter(), map(), sorted(),
// sebenarnya belum dijalankan sampai ada Terminal Operation (misalnya collect(), toList(), forEach()).




//        Intermediate Operation → operasi yang menghasilkan stream baru, tidak langsung
//    dieksekusi, sifatnya lazy (baru jalan kalau ada terminal operation).
        /*
         * filter() -> predicate
         * map() -> transform data != map di collection
         * sorted() -> mengurutkan data
         * distinct() -> menampilkan yang unique atau tidak duplicate
         * limit() -> membatasi beberapa yang akan di tampilkan
         * flatMap() -> di manipulasikan dengan return map, list, dst, bertingkat --> <List<List<List ...
         * peek() -> untuk mengecek dari data yang sebelum di alirkan dan sesudah (transform)
         * skip() -> melewati (mengabaikan si data yang dialirkan) 1, 2, 3 ,4 ,5 (skip ==2) -> 1,2 --> 3,4,5
         *  ...dll
         * */

        /*
        Terminal Operations
        * forEach() → terminal operation yang hanya mengeksekusi aksi pada setiap elemen stream.
        * Tidak mengembalikan data (return void). Biasanya untuk konsumsi data (misalnya print/log/simpan).
        * toList() → terminal operation (Java 16+) yang mengubah stream menjadi List baru. Sederhana, hanya menghasilkan List.
        *Collect(Collectors.toList()) → terminal operation yang mengubah stream menjadi List juga,
        *  tapi lebih fleksibel karena bisa diganti dengan collector lain (toSet, joining, groupingBy, dll).
        * */

        // map
        List<String> names = List.of("Tasya", "Syifa", "Satrio", "Sagas", "Joshua");
        List<String> toUpper = names.stream()
                .map(String::toUpperCase)
                .toList();
        System.out.println("original : " + names);
        System.out.println(toUpper);


        // Sort mengurutkan data

/*      Comparator.naturalOrder() -> Urut naik (ascending, default)
        Comparator.reverseOrder() -> Urut turun (descending)
        Comparator.comparing(keyExtractor) -> Urut berdasarkan field/properti tertentu ,
        contoh: Comparator.comparing(Person::getAge)
        Comparator.comparingInt(ToIntFunction)
        Comparator.comparingLong(ToLongFunction)
        Comparator.comparingDouble(ToDoubleFunction)
        --> Versi efisien untuk tipe primitif

        Comparator.thenComparing(otherComparator)  -> Jika field pertama sama, bandingkan field lain ,
        contoh: Comparator.comparing(Person::getAge).thenComparing(Person::getName)
        Comparator.reversed() -> Membalik hasil Comparator (ASC → DESC, atau sebaliknya)*/

//        -------- a- z
        List<Integer> randomNumber = List.of(11, 22, 33, 55, 66, 77, 99, 88);
        List<Integer> sortedNumber = randomNumber.stream()
                .sorted()
                .toList();
        System.out.println("Sorted number");
        System.out.println(sortedNumber);

//        z - a
        List<Integer> descSort = randomNumber.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println("descending");
        System.out.println(descSort);

        // Distinct & Limit
        List<Integer> distictNumber = randomNumber.stream()
//               Urutan mempengaruhi ( diekseskusi berurutan )
                .sorted()
                .limit(4)
                .distinct()
                .toList();
        System.out.println("distinc (no duplicate)");
        System.out.println(distictNumber);

        // flatMap -> Menjadikan 1 data dari sumber banyak data ... list dalam list
        List<List<String>> listOfList = List.of(
                List.of("Mangga", "jeruk", "delima"),
                List.of("Jangkrik", "Capung"),
                List.of("Bambu", "Kayu")
        );

        List<String> flatMap = listOfList.stream()
                .flatMap(List::stream)
                .toList();
        System.out.println(flatMap);


//        TODO : Lanjutkan coba - coba yang belum
    }
}
