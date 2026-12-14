package practice8.app;

import practice8.exception.EnergyCalculationException;
import practice8.exception.InvalidEnergyParameterException;
import practice8.model.*;
import practice8.model.*;
import practice8.model.*;
import practice8.service.EnergyService;
import practice8.storage.JsonStorage;

import java.util.*;

public class Menu {

    private final Scanner scanner = new Scanner(System.in);
    private final List<EnergyResult> results = new ArrayList<>();
    private final EnergyService energyService = new EnergyService();
    private final JsonStorage jsonStorage = new JsonStorage();

    public void start() {
        boolean running = true;
        results.addAll(jsonStorage.load());

        while (running) {

            System.out.println("Загружено результатов: " + results.size());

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
                case "10" -> demonstrateExceptionHandling();
                case "0" -> {
                    System.out.println("Программа завершена.");
                    running = false;
                }
                default -> System.out.println(
                        "Ошибка: выберите пункт от 0 до 10.");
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
        System.out.println("10. Демонстрация обработки исключений");
        System.out.println("0. Выход");
        System.out.println("=========================================");
    }

    // Выполнение расчёта через EnergyService
    private void performCalculation(EnergyCalculator calculator) {
        try {
            EnergyResult result = energyService.calculate(calculator);

            System.out.println(calculator.getDescription());
            System.out.printf("Результат: %.2f Дж%n", result.energy());
            System.out.println(calculator);

            saveResult(result);

        } catch (EnergyCalculationException e) {
            System.out.println("Ошибка расчёта: " + e.getMessage());
        }
    }

    private void saveResult(EnergyResult result) {
        results.add(result);
        jsonStorage.save(results);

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

        try {
            KineticEnergy calculator = new KineticEnergy(mass, speed);
            performCalculation(calculator);
        } catch (InvalidEnergyParameterException e) {
            System.out.println("Ошибка параметров: " + e.getMessage());
        };
    }

    private void calculatePotentialEnergy() {
        System.out.println("\n--- Потенциальная энергия ---");

        Double mass = InputUtils.readDouble(
                scanner, "Введите массу (кг): ", 0, false);
        if (mass == null) return;

        Double height = InputUtils.readDouble(
                scanner, "Введите высоту (м): ", 0, true);
        if (height == null) return;

        try {
            PotentialEnergy calculator = new PotentialEnergy(mass, height);
            performCalculation(calculator);
        } catch (InvalidEnergyParameterException e) {
            System.out.println("Ошибка параметров: " + e.getMessage());
        };
    }

    private void calculateSpringEnergy() {
        System.out.println("\n--- Энергия упругой деформации ---");

        Double stiffness = InputUtils.readDouble(
                scanner, "Введите жёсткость пружины (Н/м): ", 0, false);
        if (stiffness == null) return;

        Double deformation = InputUtils.readDouble(
                scanner, "Введите деформацию (м): ", 0, true);
        if (deformation == null) return;

        try {
            SpringEnergy calculator = new SpringEnergy(stiffness, deformation);
            performCalculation(calculator);
        } catch (InvalidEnergyParameterException e) {
            System.out.println("Ошибка параметров: " + e.getMessage());
        };
    }

    private void printProgramInfo() {
        System.out.println("\n--- Информация о программе ---");
        System.out.println("Программа предназначена для расчёта различных видов энергии.");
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

        System.out.println("\nПервый и второй объекты равны: " + calculator1.equals(calculator2));

        System.out.println("Первый и третий объекты равны: " + calculator1.equals(calculator3));

        System.out.println("\nХеш-код первого объекта: " + calculator1.hashCode());
        System.out.println("Хеш-код второго объекта: " + calculator2.hashCode());
        System.out.println("Хеш-код третьего объекта: " + calculator3.hashCode());
    }

    private void demonstratePolymorphism() {
        System.out.println("\n--- Демонстрация массива и полиморфизма ---");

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
        System.out.println("\n--- Сортировка калькуляторов по энергии ---");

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

    // Демонстрация обработки собственных исключений
    private void demonstrateExceptionHandling() {
        System.out.println("\n--- Демонстрация обработки исключений ---");

        System.out.println("\n1. Проверка InvalidEnergyParameterException:");

        try {
            new KineticEnergy(-1, 5);
        } catch (InvalidEnergyParameterException e) {
            System.out.println("Перехвачено исключение: " + e.getMessage());
        }

        System.out.println("\n2. Проверка EnergyCalculationException:");

        KineticEnergy calculator =
                new KineticEnergy(Double.MAX_VALUE, Double.MAX_VALUE);

        performCalculation(calculator);
    }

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

    private void printEnergyResult(EnergyResult result) {
        System.out.println("\nНазвание: " + result.name());
        System.out.println("Тип: " + result.type().getDescription());
        System.out.println("Описание: " + result.type().getExplanation());
        System.out.println("Формула: " + result.type().getFormula());
        System.out.printf("Энергия: %.2f Дж%n", result.energy());
    }
}
