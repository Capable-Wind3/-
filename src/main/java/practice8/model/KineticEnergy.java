package practice8.model;

import practice8.exception.InvalidEnergyParameterException;

import java.util.Objects;

public class KineticEnergy extends EnergyCalculator {

    private final double mass;
    private final double speed;

    public KineticEnergy(double mass, double speed) {
        super(EnergyType.KINETIC);

        if (!Double.isFinite(mass) || mass <= 0) {
            throw new InvalidEnergyParameterException(
                    "Масса должна быть больше нуля.");
        }

        if (!Double.isFinite(speed) || speed < 0) {
            throw new InvalidEnergyParameterException(
                    "Скорость не может быть отрицательной.");
        }
        this.mass = mass;
        this.speed = speed;
    }

    public double calculateKineticEnergy() {
        return mass * speed * speed / 2;
    }

    @Override
    public double calculateEnergy() {
        return calculateKineticEnergy();
    }

    @Override
    public String getDescription() {
        return "Кинетическая энергия: масса = " + mass
                + " кг, скорость = " + speed + " м/с";
    }

    @Override
    public String toString() {
        return super.toString()
                + ", масса = " + mass
                + ", скорость = " + speed;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;

        KineticEnergy that = (KineticEnergy) obj;

        return Double.compare(mass, that.mass) == 0
                && Double.compare(speed, that.speed) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), mass, speed);
    }
}

