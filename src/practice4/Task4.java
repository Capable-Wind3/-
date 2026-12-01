package practice4;

public class Task4 {

    public static void main(String[] args) {

        // Создаём массив родительского типа Building
        Task2.Building[] buildings = {

                // Два жилых дома
                new Task2.House("ул. Ленина, 10", 120, 2, 4),
                new Task2.House("ул. Гагарина, 25", 85, 1, 3),

                // Два офисных здания
                new Task2.OfficeBuilding("ул. Мира, 15", 300, 5, 20),
                new Task2.OfficeBuilding("ул. Центральная, 8", 180, 3, 12),

                // Две школы
                new Task2.SchoolBuilding("ул. Школьная, 1", 1000, 3, 800),
                new Task2.SchoolBuilding("ул. Молодёжная, 12", 650, 2, 500)
        };

        double totalCost = 0;

        System.out.println("========================================");
        System.out.println("   УЧЁТ ЗДАНИЙ И РАСЧЁТ ИХ ОБСЛУЖИВАНИЯ");
        System.out.println("========================================");

        for (Task2.Building building : buildings) {

            System.out.println("\n" + building.getDescription());

            System.out.println("Информация об объекте:");
            System.out.println(building.toString());

            double cost = building.getAnnualCost();

            System.out.printf(
                    "Годовая стоимость обслуживания: %.2f руб.%n",
                    cost
            );

            totalCost += cost;
        }

        System.out.println("\n========================================");
        System.out.printf(
                "ОБЩАЯ СТОИМОСТЬ ОБСЛУЖИВАНИЯ: %.2f руб.%n",
                totalCost
        );
        System.out.println("========================================");
    }
}
