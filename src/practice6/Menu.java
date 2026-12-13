
package practice6;

import practice6.calculators.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Menu {

    private final Scanner scanner = new Scanner(System.in);

    private final List<EnergyResult> results = new ArrayList<>();

    public void start() {
        boolean running = true;

        while (running) {
            printMainMenu();

            System.out.print("Выберите пункт меню: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> calculateKineticEnergy();
                case "2" -> calculatePotentialEnergy();
                case "3" -> calculateSpringEnergy();
                case "4" -> printProgramInfo();
                case "5" -> printDeveloperInfo();
                case "6" -> demonstrateEqualsAndHashCode();
                case "7" -> demonstratePolymorphism();
                case "8" -> demonstrateSorting();
                case "9" -> printResultsHistory();
                case "0" -> {
                    System.out.println("Программа завершена.");
                    running = false;
                }
                default -> System.out.println(
                        "Ошибка: выберите пункт от 0 до 9.");
            }
        }

        scanner.close();
    }

    private void printMainMenu() {
        System.out.println("\n========== КАЛЬКУЛЯТОР ЭНЕРГИИ ==========");
        System.out.println("1. Рассчитать кинетическую энергию");
        System.out.println("2. Рассчитать потенциальную энергию");
        System.out.println("3. Рассчитать энергию упругой деформации");
        System.out.println("4. Информация о программе");
        System.out.println("5. Информация о разработчике");
        System.out.println("6. Демонстрация equals() и hashCode()");
        System.out.println("7. Демонстрация массива и полиморфизма");
        System.out.println("8. Сортировка калькуляторов по энергии");
        System.out.println("9. История расчётов");
        System.out.println("0. Выход");
        System.out.println("=========================================");
    }

    // Сохранение результата расчёта
    private void saveResult(EnergyCalculator calculator) {
        EnergyResult result = new EnergyResult(
                calculator.getName(),
                calculator.getType(),
                calculator.calculateEnergy()
        );

        results.add(result);

        System.out.println("\nРезультат сохранён в историю.");
        System.out.println("Описание: " + result.type().getExplanation());
        System.out.println("Формула: " + result.type().getFormula());
    }

    private void calculateKineticEnergy() {
        System.out.println("\n--- Кинетическая энергия ---");

        Double mass = InputUtils.readDouble(
                scanner, "Введите массу (кг): ", 0, false);
        if (mass == null) return;

        Double speed = InputUtils.readDouble(
                scanner, "Введите скорость (м/с): ", 0, true);
        if (speed == null) return;

        KineticEnergy calculator = new KineticEnergy(mass, speed);

        System.out.println(calculator.getDescription());
        System.out.printf("Результат: %.2f Дж%n",
                calculator.calculateKineticEnergy());
        System.out.println(calculator);

        saveResult(calculator);
    }

    private void calculatePotentialEnergy() {
        System.out.println("\n--- Потенциальная энергия ---");

        Double mass = InputUtils.readDouble(
                scanner, "Введите массу (кг): ", 0, false);
        if (mass == null) return;

        Double height = InputUtils.readDouble(
                scanner, "Введите высоту (м): ", 0, true);
        if (height == null) return;

        PotentialEnergy calculator = new PotentialEnergy(mass, height);

        System.out.println(calculator.getDescription());
        System.out.printf("Результат: %.2f Дж%n",
                calculator.calculatePotentialEnergy());
        System.out.println(calculator);

        saveResult(calculator);
    }

    private void calculateSpringEnergy() {
        System.out.println("\n--- Энергия упругой деформации ---");

        Double stiffness = InputUtils.readDouble(
                scanner, "Введите жёсткость пружины (Н/м): ", 0, false);
        if (stiffness == null) return;

        Double deformation = InputUtils.readDouble(
                scanner, "Введите деформацию (м): ", 0, true);
        if (deformation == null) return;

        SpringEnergy calculator =
                new SpringEnergy(stiffness, deformation);

        System.out.println(calculator.getDescription());
        System.out.printf("Результат: %.2f Дж%n",
                calculator.calculateSpringEnergy());
        System.out.println(calculator);

        saveResult(calculator);
    }

    private void printProgramInfo() {
        System.out.println("\n--- Информация о программе ---");
        System.out.println(
                "Программа предназначена для расчёта различных видов энергии.");
        System.out.println("Кинетическая энергия: E = m * v^2 / 2");
        System.out.println("Потенциальная энергия: E = m * g * h");
        System.out.println("Энергия пружины: E = k * x^2 / 2");
        System.out.println("Результаты выводятся в джоулях.");
    }

    private void printDeveloperInfo() {
        System.out.println("\n--- Информация о разработчике ---");
        System.out.println("Разработчик: Шевченко Александр Дмитриевич");
        System.out.println("Группа: РИ-250931");
    }

    private void demonstrateEqualsAndHashCode() {
        System.out.println(
                "\n--- Демонстрация equals() и hashCode() ---");

        KineticEnergy calculator1 = new KineticEnergy(10, 5);
        KineticEnergy calculator2 = new KineticEnergy(10, 5);
        KineticEnergy calculator3 = new KineticEnergy(10, 7);

        System.out.println("Первый объект: " + calculator1);
        System.out.println("Второй объект: " + calculator2);
        System.out.println("Третий объект: " + calculator3);

        System.out.println("\nПервый и второй объекты равны: "
                + calculator1.equals(calculator2));

        System.out.println("Первый и третий объекты равны: "
                + calculator1.equals(calculator3));

        System.out.println("\nХеш-код первого объекта: "
                + calculator1.hashCode());
        System.out.println("Хеш-код второго объекта: "
                + calculator2.hashCode());
        System.out.println("Хеш-код третьего объекта: "
                + calculator3.hashCode());
    }

    private void demonstratePolymorphism() {
        System.out.println(
                "\n--- Демонстрация массива и полиморфизма ---");

        EnergyCalculator[] calculators = {
                new KineticEnergy(10, 5),
                new KineticEnergy(5, 4),
                new PotentialEnergy(2, 10),
                new PotentialEnergy(3, 5),
                new SpringEnergy(200, 0.5),
                new SpringEnergy(100, 0.3)
        };

        double totalEnergy = 0;

        for (EnergyCalculator item : calculators) {
            System.out.println("\n" + item.getDescription());

            System.out.printf("Энергия: %.2f Дж%n",
                    item.calculateEnergy());

            System.out.println(item);

            totalEnergy += item.calculateEnergy();
        }

        System.out.printf(
                "\nСуммарная энергия: %.2f Дж%n", totalEnergy);
    }

    private void demonstrateSorting() {
        System.out.println(
                "\n--- Сортировка калькуляторов по энергии ---");

        EnergyCalculator[] calculators = {
                new KineticEnergy(10, 5),
                new KineticEnergy(5, 4),
                new PotentialEnergy(2, 10),
                new PotentialEnergy(3, 5),
                new SpringEnergy(200, 0.5),
                new SpringEnergy(100, 0.3)
        };

        System.out.println("\nДо сортировки:");

        for (EnergyCalculator item : calculators) {
            System.out.printf("%s: %.2f Дж%n",
                    item.getName(),
                    item.calculateEnergy());
        }

        Arrays.sort(calculators);

        System.out.println("\nПосле сортировки по возрастанию:");

        for (EnergyCalculator item : calculators) {
            System.out.printf("%s: %.2f Дж%n",
                    item.getName(),
                    item.calculateEnergy());
        }
    }

    // Просмотр и сортировка истории расчётов
    private void printResultsHistory() {
        System.out.println("\n--- История расчётов ---");

        if (results.isEmpty()) {
            System.out.println("История расчётов пуста.");
            return;
        }

        System.out.println("\nСохранённые результаты:");

        for (EnergyResult result : results) {
            printEnergyResult(result);
        }

        EnergyResult[] sortedResults =
                results.toArray(new EnergyResult[0]);

        Arrays.sort(sortedResults);

        System.out.println("\nИстория по возрастанию энергии:");

        for (EnergyResult result : sortedResults) {
            printEnergyResult(result);
        }
    }

    // Вывод информации об одной записи
    private void printEnergyResult(EnergyResult result) {
        System.out.println("\nНазвание: " + result.name());
        System.out.println("Тип: " + result.type().getDescription());
        System.out.println("Описание: " + result.type().getExplanation());
        System.out.println("Формула: " + result.type().getFormula());
        System.out.printf("Энергия: %.2f Дж%n", result.energy());
    }
}
