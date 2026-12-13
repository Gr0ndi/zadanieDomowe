package org.wszib.zadanie_1;
import java.util.*;

//Filtrowanie liczb patrzystych.
//Otrzymujesz listę liczb całkowitych. Używając Stream API, wyfiltruj tylko liczby parzyste, posortuj je
//rosnąco i zwróć jako listę.

public class Zadanie1 {
    static void main() {

        List<Integer> numbers = Arrays.asList(15, 8, 23, 4, 42, 16, 11, 30, 7, 19, 2, 35, 28, 13, 6);

        Zadanie1 zadanie = new Zadanie1();
        List<Integer> result = zadanie.filterEvenNumbers(numbers);

        System.out.println(result);
    }

    public List<Integer> filterEvenNumbers(List<Integer> numbers) {
        return numbers.stream()
                .filter(x -> x % 2 == 0)
                .distinct()
                .sorted()
                .toList();
    }
}
