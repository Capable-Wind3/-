package practice4;

public class Task1 {
    public static void main(String[] args) {
        Vector2D v1 = new Vector2D(1, 2, 4, 6);
        Vector2D v2 = new Vector2D(5, 1, 7, 4);

        System.out.println("Первый вектор: " + v1);
        System.out.println("Второй вектор: " + v2);

        Vector2D sum = v1.add(v2);
        System.out.println("\nСложение: " + sum);

        double dot = v1.dotProduct(v2);
        System.out.println("Скалярное произведение: " + dot);

        Vector2D multiplied = v1.multiply(2);
        System.out.println("Умножение на 2: " + multiplied);

        System.out.println("Длина первого вектора: " + v1.length());
        System.out.println("Длина второго вектора: " + v2.length());
    }

    public static class Vector2D {

        private double x1;
        private double y1;
        private double x2;
        private double y2;

        // Конструктор
        public Vector2D(double x1, double y1, double x2, double y2) {
            this.x1 = x1;
            this.y1 = y1;
            this.x2 = x2;
            this.y2 = y2;
        }

        // Горизонтальная составляющая
        public double getDx() {
            return x2 - x1;
        }

        // Вертикальная составляющая
        public double getDy() {
            return y2 - y1;
        }

        // Сложение двух векторов
        public Vector2D add(Vector2D other) {
            double newDx = getDx() + other.getDx();
            double newDy = getDy() + other.getDy();

            return new Vector2D(
                    x1,
                    y1,
                    x1 + newDx,
                    y1 + newDy
            );
        }

        // Скалярное произведение
        public double dotProduct(Vector2D other) {
            return getDx() * other.getDx()
                    + getDy() * other.getDy();
        }

        // Умножение вектора на число
        public Vector2D multiply(double number) {
            return new Vector2D(
                    x1,
                    y1,
                    x1 + getDx() * number,
                    y1 + getDy() * number
            );
        }

        // Вычисление длины
        public double length() {
            return Math.sqrt(
                    getDx() * getDx() + getDy() * getDy()
            );
        }

        // Вывод информации о векторе
        @Override
        public String toString() {
            return "Vector2D: (" + x1 + ", " + y1 + ") -> ("
                    + x2 + ", " + y2 + ")";
        }
    }
}
