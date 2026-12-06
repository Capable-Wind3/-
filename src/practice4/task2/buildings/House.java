package practice4.task2.buildings;

import java.util.Objects;

public class House extends Building {

    private final int rooms;

    public House(String address, double area, int floors, int rooms) {
        super(address, area, floors);

        if (rooms <= 0) {
            throw new IllegalArgumentException("Количество комнат должно быть больше нуля.");
        }

        this.rooms = rooms;
    }

    public int getRooms() {
        return rooms;
    }

    @Override
    public String getDescription() {
        return "Жилой дом: " + getAddress()
                + ", комнат: " + rooms;
    }

    @Override
    public double getAnnualCost() {
        return getArea() * 500 * getFloors();
    }

    @Override
    public String toString() {
        return "House{" + super.toString()
                + ", комнат: " + rooms + "}";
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

