package practice4.task2;

import practice4.task2.buildings.Building;
import practice4.task2.buildings.House;
import practice4.task2.buildings.OfficeBuilding;
import practice4.task2.buildings.SchoolBuilding;

public class Task2 {

    public static void main(String[] args) {

        // Создание объектов
        Building house = new House(
                "ул. Ленина, 10", 120, 2, 4);

        Building office = new OfficeBuilding(
                "ул. Пушкина, 15", 300, 5, 20);

        Building school = new SchoolBuilding(
                "ул. Гагарина, 7", 1000, 3, 500);

        // Вывод информации об объектах
        System.out.println("===== ИНФОРМАЦИЯ О ЗДАНИЯХ =====");

        System.out.println("\n" + house.getDescription());
        System.out.println(house);
        System.out.printf("Годовая стоимость обслуживания: %.2f руб.%n",
                house.getAnnualCost());

        System.out.println("\n" + office.getDescription());
        System.out.println(office);
        System.out.printf("Годовая стоимость обслуживания: %.2f руб.%n",
                office.getAnnualCost());

        System.out.println("\n" + school.getDescription());
        System.out.println(school);
        System.out.printf("Годовая стоимость обслуживания: %.2f руб.%n",
                school.getAnnualCost());

        // Демонстрация equals() и hashCode()
        Building anotherHouse = new House(
                "ул. Ленина, 10", 120, 2, 4);

        System.out.println("\n===== СРАВНЕНИЕ ОБЪЕКТОВ =====");

        System.out.println("Два дома равны: "
                + house.equals(anotherHouse));

        System.out.println("Хеш-код первого дома: "
                + house.hashCode());

        System.out.println("Хеш-код второго дома: "
                + anotherHouse.hashCode());
    }
}
