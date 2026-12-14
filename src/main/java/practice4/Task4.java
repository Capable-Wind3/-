package practice4;

import practice4.task2.buildings.Building;
import practice4.task2.buildings.House;
import practice4.task2.buildings.OfficeBuilding;
import practice4.task2.buildings.SchoolBuilding;

public class Task4 {

    public static void main(String[] args) {

        // Создание массива родительского типа
        Building[] buildings = {
                new House("ул. Ленина, 10", 120, 2, 4),
                new House("ул. Мира, 15", 85, 1, 3),

                new OfficeBuilding("ул. Центральная, 20", 300, 5, 12),
                new OfficeBuilding("ул. Гагарина, 8", 180, 3, 8),

                new SchoolBuilding("ул. Школьная, 1", 1000, 3, 500),
                new SchoolBuilding("ул. Молодёжная, 5", 650, 2, 300)
        };

        double totalCost = 0;

        System.out.println("========== СПИСОК ЗДАНИЙ ==========");

        // Обработка всего массива одним циклом
        for (Building building : buildings) {

            System.out.println("\n" + building.getDescription());

            // Вывод объекта через toString()
            System.out.println(building.toString());

            // Расчёт годовой стоимости обслуживания
            double annualCost = building.getAnnualCost();

            System.out.printf(
                    "Годовая стоимость обслуживания: %.2f руб.%n",
                    annualCost
            );

            totalCost += annualCost;
        }

        System.out.println("\n===================================");

        System.out.printf(
                "Общая стоимость обслуживания всех зданий: %.2f руб.%n",
                totalCost
        );
    }
}
