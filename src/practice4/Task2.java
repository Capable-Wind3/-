
package practice4;

import java.util.Objects;

public class Task2 {

    public static void main(String[] args) {

        // Создаём объекты через родительский тип Building
        Building house = new House(
                "ул. Ленина, 10", 120, 2, 5
        );

        Building office = new OfficeBuilding(
                "ул. Пушкина, 15", 500, 5, 20
        );

        Building school = new SchoolBuilding(
                "ул. Мира, 25", 1000, 3, 800
        );

        // Создаём массив зданий родительского типа
        Building[] buildings = {house, office, school};

        // Выводим информацию о каждом здании
        for (Building building : buildings) {
            System.out.println(building.getDescription());
            System.out.println("Годовая стоимость: "
                    + building.getAnnualCost() + " руб.");
            System.out.println(building);
            System.out.println("--------------------------------");
        }

        // Проверка equals() и hashCode()
        Building house2 = new House(
                "ул. Ленина, 10", 120, 2, 5
        );

        System.out.println("Сравнение домов: " + house.equals(house2));
        System.out.println("HashCode первого дома: "
                + house.hashCode());
        System.out.println("HashCode второго дома: "
                + house2.hashCode());
    }

    // Базовый класс
    public static abstract class Building {

        private String address;
        private double area;
        private int floors;

        public Building(String address, double area, int floors) {
            this.address = address;
            this.area = area;
            this.floors = floors;
        }

        public String getAddress() {
            return address;
        }

        public double getArea() {
            return area;
        }

        public int getFloors() {
            return floors;
        }

        // Общие методы, реализация которых зависит от типа здания
        public abstract String getDescription();

        public abstract double getAnnualCost();

        // toString()
        @Override
        public String toString() {
            return "Building{" +
                    "address='" + address + '\'' +
                    ", area=" + area +
                    ", floors=" + floors +
                    '}';
        }

        // equals()
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;

            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }

            Building building = (Building) obj;

            return Double.compare(area, building.area) == 0
                    && floors == building.floors
                    && Objects.equals(address, building.address);
        }

        // hashCode()
        @Override
        public int hashCode() {
            return Objects.hash(getClass(), address, area, floors);
        }
    }

    // Класс жилого дома
    public static class House extends Building {

        private int rooms;

        public House(String address, double area,
                     int floors, int rooms) {
            super(address, area, floors);
            this.rooms = rooms;
        }

        @Override
        public String getDescription() {
            return "Жилой дом. Адрес: " + getAddress()
                    + ", площадь: " + getArea()
                    + " м², этажей: " + getFloors()
                    + ", комнат: " + rooms;
        }

        @Override
        public double getAnnualCost() {
            return getArea() * 500 * getFloors();
        }

        @Override
        public String toString() {
            return super.toString() +
                    ", rooms=" + rooms;
        }

        @Override
        public boolean equals(Object obj) {
            if (!super.equals(obj)) return false;

            House house = (House) obj;
            return rooms == house.rooms;
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), rooms);
        }
    }

    // Класс офисного здания
    public static class OfficeBuilding extends Building {

        private int offices;

        public OfficeBuilding(String address, double area,
                              int floors, int offices) {
            super(address, area, floors);
            this.offices = offices;
        }

        @Override
        public String getDescription() {
            return "Офисное здание. Адрес: " + getAddress()
                    + ", площадь: " + getArea()
                    + " м², этажей: " + getFloors()
                    + ", офисов: " + offices;
        }

        @Override
        public double getAnnualCost() {
            return getArea() * 800 * getFloors();
        }

        @Override
        public String toString() {
            return super.toString() +
                    ", offices=" + offices;
        }

        @Override
        public boolean equals(Object obj) {
            if (!super.equals(obj)) return false;

            OfficeBuilding office = (OfficeBuilding) obj;
            return offices == office.offices;
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), offices);
        }
    }

    // Класс школьного здания
    public static class SchoolBuilding extends Building {

        private int students;

        public SchoolBuilding(String address, double area,
                              int floors, int students) {
            super(address, area, floors);
            this.students = students;
        }

        @Override
        public String getDescription() {
            return "Школа. Адрес: " + getAddress()
                    + ", площадь: " + getArea()
                    + " м², этажей: " + getFloors()
                    + ", учеников: " + students;
        }

        @Override
        public double getAnnualCost() {
            return getArea() * 600 * getFloors();
        }

        @Override
        public String toString() {
            return super.toString() +
                    ", students=" + students;
        }

        @Override
        public boolean equals(Object obj) {
            if (!super.equals(obj)) return false;

            SchoolBuilding school = (SchoolBuilding) obj;
            return students == school.students;
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), students);
        }
    }
}

