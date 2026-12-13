package org.wszib.zadanie_2;
import java.util.*;


// Przetwarzanie listy produktów
// Masz listę produktów.
// Używając Stream API, znajdź wszystkie
// produkty z kategorii "Elektronika", które kosztują więcej
// niż 1000 zł, posortuj je według ceny malejąco i zwróć listę ich nazw.

public class Zadanie2 {
    static void main() {
        List<Product> products = Arrays.asList(
                new Product("Laptop Dell", "Elektronika", 3500.00),
                new Product("Mysz Logitech", "Elektronika", 150.00),
                new Product("Monitor Samsung", "Elektronika", 1200.00),
                new Product("Klawiatura Razer", "Elektronika", 450.00),
                new Product("Smartfon iPhone", "Elektronika", 4500.00),
                new Product("Krzesło biurowe", "Meble", 800.00),
                new Product("Słuchawki Sony", "Elektronika", 350.00),
                new Product("Tablet Samsung", "Elektronika", 2200.00),
                new Product("Biurko", "Meble", 1500.00),
                new Product("Drukarka HP", "Elektronika", 900.00)
        );

        Zadanie2 zadanie = new Zadanie2();
        List<String> result = zadanie.getExpensiveElectronics(products);
        System.out.println(result);
    }

    public List<String> getExpensiveElectronics(List<Product> products) {
        return products.stream()
                .filter(p -> "Elektronika".equals(p.getCategory()))
                .filter(p -> p.getPrice() > 1000)
                .sorted(Comparator.comparingDouble(Product::getPrice).reversed())
                .map(Product::getName)
                .toList();
    }
}
