package org.wszib.zadanie_3;
import java.util.*;
import java.util.stream.Collectors;


//**Opis:**
//Masz listę pracowników. Używając Stream API, wykonaj następujące operacje:
// 1. Pogrupuj pracowników według działu
// 2. Dla każdego działu oblicz średnią pensję
// 3. Zwróć mapę, gdzie kluczem jest nazwa działu, a wartością średnia pensja w tym dziale (zaokrąglona do 2 miejsc po przecinku)
// 4. Uwzględnij tylko działy, gdzie średnia pensja przekracza 5000 zł


public class Zadanie3 {
    private static final double AVERAGE_SALARY = 5000.0;

    static void main() {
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

        System.out.println(new Zadanie3().getHighPayingDepartments(employees));
    }

    public Map<String, Double> getHighPayingDepartments(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)
                ))
                .entrySet().stream()
                .filter(entry -> entry.getValue() > AVERAGE_SALARY)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> Math.round(entry.getValue() * 100.0) / 100.0
                ));
    }
}