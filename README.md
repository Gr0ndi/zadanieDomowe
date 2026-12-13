Witam,

Przepraszam za opóźnienie w podesłaniu zadania. Z powodu mojego opóźnienie przedłużam termin oddania zadania do 13.12.2026 EOD.

Tak jak mówiłem możecie używać narzędzi AI do rozwiązania zadania, musicie jednak rozumieć dlaczego coś znajduje się w kodzie i dlaczego jest to rozwiązane w taki a nie inny sposób - mogę was o to pytać jeśli będę miał jakieś wątpliwości.

Rozwiązane zadanie wrzucacie na git (nich to będzie jeden projekt) i podsyłacie mi link tutaj (SUSZI). Chciałbym dostać cały katalog projektu tak jak wygląda on w intellij. Pliki txt i inne tego typu cuda nie będą akceptowane. W razie jakichkolwiek pytań jestem do Państwa dyspozycji.

Treść zadania poniżej z małymi podpowiedziami:

# Zadanie 1 - Stream API w Javie

## Cel zadania
Praktyczne zastosowanie Stream API w Javie do przetwarzania kolekcji danych. Każde zadanie wymaga implementacji jednego lub kilku strumieni, które rozwiążą podany problem.

## Zasady (ważne)
- **Nie pisz testów** (JUnit itp.). Zadanie ma być rozwiązane wyłącznie kodem produkcyjnym i prostą prezentacją wyników.
- **Skopiuj klasy modeli i dane wejściowe z treści zadania** (poniżej) do swojego projektu i użyj ich w rozwiązaniach.
- Każde rozwiązanie ma wykorzystywać **Stream API**. Rozwiązania oparte o pętle `for`/`while` nie będą punktowane.

---

## Zadanie 1 - BARDZO ŁATWE (1.5 punkta)
### Filtrowanie liczb parzystych

**Opis:**
Otrzymujesz listę liczb całkowitych. Używając Stream API, wyfiltruj tylko liczby parzyste, posortuj je rosnąco i zwróć jako listę.

**Dane wejściowe:**
```java
List<Integer> numbers = Arrays.asList(15, 8, 23, 4, 42, 16, 11, 30, 7, 19, 2, 35, 28, 13, 6);
```

**Oczekiwany wynik:**
```java
[2, 4, 6, 8, 16, 28, 30, 42]
```

**Wymagania:**
- Użyj Stream API
- Zastosuj operację `filter()`
- Użyj `sorted()`
- Zwróć wynik jako `List<Integer>`

**Przykładowa sygnatura metody:**
```java
public List<Integer> filterEvenNumbers(List<Integer> numbers) {
// Twoja implementacja
}
```

---

## Zadanie 2 - ŁATWE (2 punkty)
### Przetwarzanie listy produktów

**Opis:**
Masz listę produktów. Używając Stream API, znajdź wszystkie produkty z kategorii "Elektronika", które kosztują więcej niż 1000 zł, posortuj je według ceny malejąco i zwróć listę ich nazw.

**Dane wejściowe:**
```java
class Product {
private String name;
private String category;
private double price;

// konstruktor, gettery, settery
}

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
```

**Oczekiwany wynik:**
```java
["Smartfon iPhone", "Laptop Dell", "Tablet Samsung", "Monitor Samsung"]
```

**Wymagania:**
- Użyj Stream API
- Filtruj po kategorii "Elektronika"
- Filtruj produkty droższe niż 1000 zł
- Sortuj według ceny malejąco
- Zwróć listę nazw produktów

**Przykładowa sygnatura metody:**
```java
public List<String> getExpensiveElectronics(List<Product> products) {
// Twoja implementacja
}
```

---

## Zadanie 3 - ŚREDNIE (3 punkty)
### Analiza danych pracowników

**Opis:**
Masz listę pracowników. Używając Stream API, wykonaj następujące operacje:
1. Pogrupuj pracowników według działu
2. Dla każdego działu oblicz średnią pensję
3. Zwróć mapę, gdzie kluczem jest nazwa działu, a wartością średnia pensja w tym dziale (zaokrąglona do 2 miejsc po przecinku)
4. Uwzględnij tylko działy, gdzie średnia pensja przekracza 5000 zł

**Dane wejściowe:**
```java
class Employee {
private String name;
private String department;
private double salary;

// konstruktor, gettery, settery
}

List<Employee> employees = Arrays.asList(
new Employee("Anna Kowalska", "IT", 8000.00),
new Employee("Jan Nowak", "IT", 7500.00),
new Employee("Maria Wiśniewska", "HR", 4500.00),
new Employee("Piotr Zieliński", "IT", 9000.00),
new Employee("Katarzyna Lewandowska", "HR", 4800.00),
new Employee("Tomasz Kamiński", "Sprzedaż", 5500.00),
new Employee("Agnieszka Wójcik", "Sprzedaż", 6000.00),
new Employee("Michał Kowalczyk", "IT", 8500.00),
new Employee("Ewa Szymańska", "HR", 5000.00),
new Employee("Paweł Dąbrowski", "Sprzedaż", 5800.00),
new Employee("Magdalena Król", "Marketing", 6500.00),
new Employee("Krzysztof Piotrowski", "Marketing", 7000.00),
new Employee("Joanna Grabowska", "HR", 4200.00),
new Employee("Adam Pawlak", "Sprzedaż", 6200.00)
);
```

**Oczekiwany wynik:**
```java
{
"IT" = 8250.00,
"Sprzedaż" = 5875.00,
"Marketing" = 6750.00
}
```
(Dział HR ma średnią 4625.00, więc nie powinien być uwzględniony)

**Wymagania:**
- Użyj Stream API
- Użyj `Collectors.groupingBy()`
- Użyj `Collectors.averagingDouble()`
- Zaokrąglij wyniki do 2 miejsc po przecinku
- Filtruj działy ze średnią pensją > 5000
- Zwróć `Map<String, Double>`

**Przykładowa sygnatura metody:**
```java
public Map<String, Double> getHighPayingDepartments(List<Employee> employees) {
// Twoja implementacja
}
```

---

## Zadanie 4 - TRUDNE (3.5 punkta)
### Analiza zamówień e-commerce

**Opis:**
Masz listę zamówień z systemu e-commerce. Każde zamówienie zawiera listę produktów. Używając Stream API, wykonaj złożoną analizę:

1. Znajdź wszystkie zamówienia ze statusem "ZREALIZOWANE"
2. Z tych zamówień wyciągnij wszystkie produkty
3. Pogrupuj produkty według kategorii
4. Dla każdej kategorii znajdź 3 najczęściej zamawianych produktów (według liczby wystąpień)
5. Zwróć mapę, gdzie:
- Klucz: nazwa kategorii
- Wartość: lista obiektów zawierających nazwę produktu i liczbę zamówień

**Dane wejściowe:**
```java
class OrderItem {
private String productName;
private String category;
private int quantity;
private double price;

// konstruktor, gettery, settery
}

class Order {
private String orderId;
private String status; // "ZREALIZOWANE", "W TRAKCIE", "ANULOWANE"
private List<OrderItem> items;

// konstruktor, gettery, settery
}

List<Order> orders = Arrays.asList(
new Order("ORD001", "ZREALIZOWANE", Arrays.asList(
new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
new OrderItem("Mysz Logitech", "Elektronika", 2, 150),
new OrderItem("Biurko Ikea", "Meble", 1, 800)
)),
new Order("ORD002", "ZREALIZOWANE", Arrays.asList(
new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
new OrderItem("Monitor Samsung", "Elektronika", 1, 1200),
new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500)
)),
new Order("ORD003", "W TRAKCIE", Arrays.asList(
new OrderItem("Smartfon iPhone", "Elektronika", 1, 4500)
)),
new Order("ORD004", "ZREALIZOWANE", Arrays.asList(
new OrderItem("Monitor Samsung", "Elektronika", 2, 1200),
new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
new OrderItem("Lampa LED", "Oświetlenie", 3, 120)
)),
new Order("ORD005", "ZREALIZOWANE", Arrays.asList(
new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
new OrderItem("Biurko Ikea", "Meble", 1, 800),
new OrderItem("Lampa LED", "Oświetlenie", 2, 120)
)),
new Order("ORD006", "ZREALIZOWANE", Arrays.asList(
new OrderItem("Mysz Logitech", "Elektronika", 1, 150),
new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500)
)),
new Order("ORD007", "ANULOWANE", Arrays.asList(
new OrderItem("Tablet Samsung", "Elektronika", 1, 2200)
)),
new Order("ORD008", "ZREALIZOWANE", Arrays.asList(
new OrderItem("Monitor Samsung", "Elektronika", 1, 1200),
new OrderItem("Lampa LED", "Oświetlenie", 1, 120),
new OrderItem("Dywan", "Dekoracje", 1, 350)
)),
new Order("ORD009", "ZREALIZOWANE", Arrays.asList(
new OrderItem("Mysz Logitech", "Elektronika", 3, 150),
new OrderItem("Biurko Ikea", "Meble", 1, 800)
)),
new Order("ORD010", "ZREALIZOWANE", Arrays.asList(
new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500),
new OrderItem("Dywan", "Dekoracje", 1, 350)
))
);
```

**Oczekiwany wynik:**
```java
class ProductStats {
private String productName;
private long orderCount; // liczba zamówień zawierających ten produkt

// konstruktor, gettery, settery
}

Map<String, List<ProductStats>> result = {
"Elektronika" = [
ProductStats("Laptop Dell", 3),
ProductStats("Monitor Samsung", 3),
ProductStats("Mysz Logitech", 3)
],
"Meble" = [
ProductStats("Biurko Ikea", 3),
ProductStats("Krzesło Herman Miller", 3)
],
"Oświetlenie" = [
ProductStats("Lampa LED", 3)
],
"Dekoracje" = [
ProductStats("Dywan", 2)
]
}
```

**Wymagania:**
- Użyj Stream API (w tym `flatMap()` do spłaszczenia struktury)
- Filtruj zamówienia po statusie "ZREALIZOWANE"
- Wyciągnij wszystkie produkty ze wszystkich zamówień
- Pogrupuj produkty według kategorii
- Policz wystąpienia każdego produktu
- Dla każdej kategorii wybierz maksymalnie 3 najpopularniejsze produkty
- Sortuj produkty w kategorii według liczby zamówień malejąco
- Zwróć `Map<String, List<ProductStats>>`

**Przykładowa sygnatura metody:**
```java
public Map<String, List<ProductStats>> getTopProductsByCategory(List<Order> orders) {
// Twoja implementacja
}
```


## Wskazówki ogólne

1. **Import wymaganych klas:**
```java
import java.util.*;
import java.util.stream.*;
import java.util.function.*;
```

2. **Zaokrąglanie do 2 miejsc po przecinku:**
```java
Math.round(value * 100.0) / 100.0
```

3. **FlatMap** - używany do spłaszczania zagnieżdżonych struktur:
```java
list.stream()
.flatMap(order -> order.getItems().stream())
```

4. **Collectors.groupingBy** z dodatkowym kolektorem:
```java
Collectors.groupingBy(
Employee::getDepartment,
Collectors.averagingDouble(Employee::getSalary)
)
```

5. **Liczenie wystąpień:**
```java
Collectors.groupingBy(
Function.identity(),
Collectors.counting()
)