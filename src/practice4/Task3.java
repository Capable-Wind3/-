package practice4;

import java.util.Objects;
import java.util.Scanner;

public class Task3 {

    private static final Scanner scanner = new Scanner(System.in);
    private static final double G = 9.81;

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMainMenu();
            System.out.print("\nВыберите пункт меню: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> calculateKineticEnergy();
                case "2" -> calculatePotentialEnergy();
                case "3" -> calculateSpringEnergy();
                case "4" -> printProgramInfo();
                case "5" -> printDeveloperInfo();
                case "6" -> demonstrateEqualsAndHashCode();
                case "0" -> {
                    running = false;
                    System.out.println("\nПрограмма завершена.");
                }
                default -> System.out.println("Ошибка! Выберите пункт от 0 до 6.");
            }
        }

        scanner.close();
    }

    // Главное меню
    private static void printMainMenu() {
        System.out.println("\n==================================");
        System.out.println("       КАЛЬКУЛЯТОР ЭНЕРГИИ");
        System.out.println("==================================");
        System.out.println("1. Рассчитать кинетическую энергию");
        System.out.println("2. Рассчитать потенциальную энергию");
        System.out.println("3. Рассчитать энергию упругости");
        System.out.println("4. Информация о программе");
        System.out.println("5. Информация о разработчике");
        System.out.println("6. Демонстрация equals() и hashCode()");
        System.out.println("0. Выход");
        System.out.println("==================================");
    }

    private static void calculateKineticEnergy() {
        System.out.println("\n--- Кинетическая энергия ---");
        System.out.println("Формула: E = m * v^2 / 2");

        Double mass = readDouble(
                "Введите массу (кг): ", 0, false
        );
        if (mass == null) return;

        Double speed = readDouble(
                "Введите скорость (м/с): ", 0, true
        );
        if (speed == null) return;

        EnergyCalculator calculator = new KineticEnergy(mass, speed);
        printResult(calculator);
    }

    private static void calculatePotentialEnergy() {
        System.out.println("\n--- Потенциальная энергия ---");
        System.out.println("Формула: E = m * g * h");
        System.out.println("Ускорение свободного падения: " + G + " м/с^2");

        Double mass = readDouble(
                "Введите массу (кг): ", 0, false
        );
        if (mass == null) return;

        Double height = readDouble(
                "Введите высоту (м): ", 0, true
        );
        if (height == null) return;

        EnergyCalculator calculator = new PotentialEnergy(mass, height);
        printResult(calculator);
    }

    private static void calculateSpringEnergy() {
        System.out.println("\n--- Энергия упругости ---");
        System.out.println("Формула: E = k * x^2 / 2");

        Double stiffness = readDouble(
                "Введите жёсткость пружины (Н/м): ", 0, false
        );
        if (stiffness == null) return;

        Double deformation = readDouble(
                "Введите деформацию (м): ", 0, true
        );
        if (deformation == null) return;

        EnergyCalculator calculator =
                new SpringEnergy(stiffness, deformation);

        printResult(calculator);
    }

    // Вывод результата
    private static void printResult(EnergyCalculator calculator) {
        System.out.println("\nРезультат расчёта:");
        System.out.println(calculator.getDescription());
        System.out.printf("Энергия: %.2f Дж%n",
                calculator.calculateEnergy());
    }

    // Ввод числа с проверкой
    private static Double readDouble(String message, double minValue,
                                     boolean minInclusive) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("q")) {
                System.out.println("Возврат в главное меню...");
                return null;
            }

            try {
                double value = Double.parseDouble(
                        input.replace(',', '.')
                );

                if (!Double.isFinite(value)) {
                    System.out.println("Ошибка! Введите конечное число.");
                    continue;
                }

                boolean invalid = minInclusive
                        ? value < minValue
                        : value <= minValue;

                if (invalid) {
                    System.out.println("Ошибка! Значение должно быть "
                            + (minInclusive ? "не меньше " : "больше ")
                            + minValue + ". Повторите ввод.");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.println(
                        "Ошибка! Введите корректное число или q для возврата."
                );
            }
        }
    }

    // Информация о программе
    private static void printProgramInfo() {
        System.out.println("\n--- Информация о программе ---");
        System.out.println("Название: Калькулятор энергии");
        System.out.println("Программа рассчитывает три вида энергии:");
        System.out.println("1. Кинетическая энергия");
        System.out.println("2. Потенциальная энергия");
        System.out.println("3. Энергия упругости");
        System.out.println("\nДля возврата в меню нажмите Enter.");
        scanner.nextLine();
    }

    // Информация о разработчике
    private static void printDeveloperInfo() {
        System.out.println("\n--- Информация о разработчике ---");
        System.out.println("ФИО: Шевченко Александр Дмитриевич");
        System.out.println("Группа: РИ-250931");
        System.out.println("\nДля возврата в меню нажмите Enter.");
        scanner.nextLine();
    }

    // Отдельная демонстрация equals() и hashCode()
    private static void demonstrateEqualsAndHashCode() {
        System.out.println("\n--- Демонстрация equals() и hashCode() ---");

        EnergyCalculator calculator1 =
                new KineticEnergy(10, 5);

        EnergyCalculator calculator2 =
                new KineticEnergy(10, 5);

        EnergyCalculator calculator3 =
                new KineticEnergy(10, 7);

        System.out.println("\nСозданы три объекта:");
        System.out.println("Объект 1: " + calculator1);
        System.out.println("Объект 2: " + calculator2);
        System.out.println("Объект 3: " + calculator3);

        System.out.println("\nСравнение объектов:");
        System.out.println("Объект 1 equals объект 2: "
                + calculator1.equals(calculator2));

        System.out.println("Объект 1 equals объект 3: "
                + calculator1.equals(calculator3));

        System.out.println("\nХеш-коды объектов:");
        System.out.println("Объект 1: " + calculator1.hashCode());
        System.out.println("Объект 2: " + calculator2.hashCode());
        System.out.println("Объект 3: " + calculator3.hashCode());

        System.out.println("\nПояснение:");
        System.out.println("Объекты 1 и 2 имеют одинаковые параметры,");
        System.out.println("поэтому equals() возвращает true,");
        System.out.println("а hashCode() возвращает одинаковые значения.");

        System.out.println("\nОбъект 3 имеет другую скорость,");
        System.out.println("поэтому он не равен первым двум объектам.");

        System.out.println("\nДля возврата в меню нажмите Enter.");
        scanner.nextLine();
    }

    // Родительский абстрактный класс
    public static abstract class EnergyCalculator {

        private final String name;

        public EnergyCalculator(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public abstract double calculateEnergy();

        public abstract String getDescription();

        @Override
        public String toString() {
            return "Тип энергии: " + name;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;

            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }

            EnergyCalculator other = (EnergyCalculator) obj;

            return Objects.equals(name, other.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(getClass(), name);
        }
    }

    // Кинетическая энергия
    public static class KineticEnergy extends EnergyCalculator {

        private final double mass;
        private final double speed;

        public KineticEnergy(double mass, double speed) {
            super("Кинетическая энергия");
            this.mass = mass;
            this.speed = speed;
        }

        @Override
        public double calculateEnergy() {
            return mass * speed * speed / 2;
        }

        @Override
        public String getDescription() {
            return "Кинетическая энергия: масса = "
                    + mass + " кг, скорость = " + speed + " м/с";
        }

        @Override
        public String toString() {
            return super.toString()
                    + ", масса = " + mass
                    + ", скорость = " + speed;
        }

        @Override
        public boolean equals(Object obj) {
            if (!super.equals(obj)) return false;

            KineticEnergy other = (KineticEnergy) obj;

            return Double.compare(mass, other.mass) == 0
                    && Double.compare(speed, other.speed) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), mass, speed);
        }
    }

    // Потенциальная энергия
    public static class PotentialEnergy extends EnergyCalculator {

        private final double mass;
        private final double height;

        public PotentialEnergy(double mass, double height) {
            super("Потенциальная энергия");
            this.mass = mass;
            this.height = height;
        }

        @Override
        public double calculateEnergy() {
            return mass * G * height;
        }

        @Override
        public String getDescription() {
            return "Потенциальная энергия: масса = "
                    + mass + " кг, высота = " + height + " м";
        }

        @Override
        public String toString() {
            return super.toString()
                    + ", масса = " + mass
                    + ", высота = " + height;
        }

        @Override
        public boolean equals(Object obj) {
            if (!super.equals(obj)) return false;

            PotentialEnergy other = (PotentialEnergy) obj;

            return Double.compare(mass, other.mass) == 0
                    && Double.compare(height, other.height) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), mass, height);
        }
    }

    // Энергия упругости
    public static class SpringEnergy extends EnergyCalculator {

        private final double stiffness;
        private final double deformation;

        public SpringEnergy(double stiffness, double deformation) {
            super("Энергия упругости");
            this.stiffness = stiffness;
            this.deformation = deformation;
        }

        @Override
        public double calculateEnergy() {
            return stiffness * deformation * deformation / 2;
        }

        @Override
        public String getDescription() {
            return "Энергия упругости: жёсткость = "
                    + stiffness + " Н/м, деформация = "
                    + deformation + " м";
        }

        @Override
        public String toString() {
            return super.toString()
                    + ", жёсткость = " + stiffness
                    + ", деформация = " + deformation;
        }

        @Override
        public boolean equals(Object obj) {
            if (!super.equals(obj)) return false;

            SpringEnergy other = (SpringEnergy) obj;

            return Double.compare(stiffness, other.stiffness) == 0
                    && Double.compare(deformation, other.deformation) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(
                    super.hashCode(), stiffness, deformation
            );
        }
    }
}
