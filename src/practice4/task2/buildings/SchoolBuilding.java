package practice4.task2.buildings;

import java.util.Objects;

public class SchoolBuilding extends Building {

    private final int students;

    public SchoolBuilding(
            String address,
            double area,
            int floors,
            int students
    ) {
        super(address, area, floors);

        if (students <= 0) {
            throw new IllegalArgumentException("Количество учеников должно быть больше нуля.");
        }

        this.students = students;
    }

    public int getStudents() {
        return students;
    }

    @Override
    public String getDescription() {
        return "Школьное здание: " + getAddress()
                + ", учащихся: " + students;
    }

    @Override
    public double getAnnualCost() {
        return getArea() * 600 * getFloors();
    }

    @Override
    public String toString() {
        return "SchoolBuilding{" + super.toString()
                + ", учащихся: " + students + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;

        SchoolBuilding building = (SchoolBuilding) obj;
        return students == building.students;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), students);
    }
}

