package practice4.task1;

public class Vector2D {

    private final double x1;
    private final double y1;
    private final double x2;
    private final double y2;

    // Конструктор
    public Vector2D(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    // Получение горизонтальной составляющей вектора
    public double getDx() {
        return x2 - x1;
    }

    // Получение вертикальной составляющей вектора
    public double getDy() {
        return y2 - y1;
    }

    // Сложение двух векторов
    public Vector2D add(Vector2D other) {
        double newX2 = x1 + getDx() + other.getDx();
        double newY2 = y1 + getDy() + other.getDy();

        return new Vector2D(x1, y1, newX2, newY2);
    }

    // Скалярное произведение
    public double dotProduct(Vector2D other) {
        return getDx() * other.getDx()
                + getDy() * other.getDy();
    }

    // Умножение вектора на число
    public Vector2D multiply(double number) {
        double newX2 = x1 + getDx() * number;
        double newY2 = y1 + getDy() * number;

        return new Vector2D(x1, y1, newX2, newY2);
    }

    // Вычисление длины вектора
    public double length() {
        return Math.sqrt(getDx() * getDx()
                + getDy() * getDy());
    }

    // Строковое представление объекта
    @Override
    public String toString() {
        return "(" + x1 + ", " + y1 + ") -> ("
                + x2 + ", " + y2 + ")";
    }
}
