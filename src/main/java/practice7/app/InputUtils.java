package practice7.app;

import java.util.Scanner;

public class InputUtils {

    public static Double readDouble(
            Scanner scanner,
            String message,
            double minValue,
            boolean minInclusive
    ) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("q")) {
                System.out.println("Возврат в главное меню.");
                return null;
            }

            try {
                double value = Double.parseDouble(
                        input.replace(',', '.'));

                boolean valid = Double.isFinite(value)
                        && (minInclusive
                        ? value >= minValue
                        : value > minValue);

                if (valid) {
                    return value;
                }

                System.out.println(
                        "Некорректное значение. Повторите ввод.");

            } catch (NumberFormatException e) {
                System.out.println(
                        "Ошибка: введите число. Повторите ввод.");
            }
        }
    }
}
