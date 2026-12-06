package practice4.task2.buildings;

import java.util.Objects;

public abstract class Building {

    private final String address;
    private final double area;
    private final int floors;

    public Building(String address, double area, int floors) {
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Адрес не может быть пустым.");
        }

        if (!Double.isFinite(area) || area <= 0) {
            throw new IllegalArgumentException("Площадь должна быть больше нуля.");
        }

        if (floors <= 0) {
            throw new IllegalArgumentException("Количество этажей должно быть больше нуля.");
        }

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

    public abstract String getDescription();

    public abstract double getAnnualCost();

    @Override
    public String toString() {
        return "Адрес: " + address
                + ", площадь: " + area + " м²"
                + ", этажей: " + floors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Building building = (Building) obj;

        return Double.compare(area, building.area) == 0
                && floors == building.floors
                && Objects.equals(address, building.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), address, area, floors);
    }
}
