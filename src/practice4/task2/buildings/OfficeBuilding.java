package practice4.task2.buildings;

import java.util.Objects;

public class OfficeBuilding extends Building {

    private final int offices;

    public OfficeBuilding(
            String address,
            double area,
            int floors,
            int offices
    ) {
        super(address, area, floors);

        if (offices <= 0) {
            throw new IllegalArgumentException("Количество офисов должно быть больше нуля.");
        }

        this.offices = offices;
    }

    public int getOffices() {
        return offices;
    }

    @Override
    public String getDescription() {
        return "Офисное здание: " + getAddress()
                + ", офисов: " + offices;
    }

    @Override
    public double getAnnualCost() {
        return getArea() * 800 * getFloors();
    }

    @Override
    public String toString() {
        return "OfficeBuilding{" + super.toString()
                + ", офисов: " + offices + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;

        OfficeBuilding building = (OfficeBuilding) obj;
        return offices == building.offices;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), offices);
    }
}

