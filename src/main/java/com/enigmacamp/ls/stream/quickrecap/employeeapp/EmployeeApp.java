package com.enigmacamp.ls.stream.quickrecap.employeeapp;

import java.util.Arrays;
import java.util.List;

public class EmployeeApp {
    public static void main(String[] args) {
        List<Employee> employes = Arrays.asList(
                new Employee("Mega Pangastuti", "Engineering", 75000, 28),
                new Employee("Syifa Hadju", "Marketing", 65000, 20),
                new Employee("Sagas Simanjuntak", "Engineering", 76000, 25),
                new Employee("Tasya Timhoti", "HR", 60000, 26),
                new Employee("Abiel Leiba", "Engineering", 75000, 26),
                new Employee("Satrio 008", "Marketing", 7000, 24),
                new Employee("Joshua Air Kolam", "HR", 50000, 24)

        );

//        No 4.
        employes.stream()
                .filter(employe -> employe.departement().equalsIgnoreCase("EngiNeeRing") && employe.salary() > 75_000)
                .forEach(System.out::println);

//        atau
        List<Employee> employe = employes.stream()
                .filter(employ -> employ.departement().equalsIgnoreCase("engineering") && employ.salary() > 75_000)
                .toList();
        System.out.println("With Variable : ");
        System.out.println(employe);
    }
    /*
    * 1.Cari semua karyawan yang departementnya 'Engineering'
    * 2.Cari semua karyawan yang gajinya > 70_000
    * 3.Cari semua karyawan yang umurnya > 25 - 30
    * 4.Cari semua karyawan yang ada di Departmen "Engineering" yang gajinya >75_000
    * 5.Cari semua karyawan yang  departmennya HR atau Marketing
    * 6.Cari semua karyawan yang nama depannya dimulai dari huruf "A"
    * 7.Cari semua karyawan yang gajinya antara 60_000 s.d 80_000
    * 8.Cari semua karyawan yang umurnya > 25
    * 9. Cari semua karyawan yang namanya ada "ga" --> contains
    * 10. 3 Karyawan teratas yang gajinya > 65_000
    * */

//    Repository -> tempat / file yang digunakan untuk memanipulasi database

}
