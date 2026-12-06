package practice4.task1;

public class Task1 {

    public static void main(String[] args) {

        // Создание двух векторов
        Vector2D v1 = new Vector2D(1, 2, 4, 6);
        Vector2D v2 = new Vector2D(5, 1, 7, 4);

        System.out.println("Первый вектор: " + v1);
        System.out.println("Второй вектор: " + v2);

        // Сложение векторов
        Vector2D sum = v1.add(v2);
        System.out.println("\nСумма векторов: " + sum);

        // Скалярное произведение
        double scalarProduct = v1.dotProduct(v2);
        System.out.println("Скалярное произведение: "
                + scalarProduct);

        // Умножение вектора на число
        Vector2D multiplied = v1.multiply(2);
        System.out.println("Умножение первого вектора на 2: "
                + multiplied);

        // Длина первого вектора
        System.out.println("Длина первого вектора: "
                + v1.length());
    }
}
