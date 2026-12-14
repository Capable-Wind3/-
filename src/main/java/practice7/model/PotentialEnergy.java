package practice7.model;

import java.util.Objects;

import practice7.exception.InvalidEnergyParameterException;

public class PotentialEnergy extends EnergyCalculator {

    private static final double G = 9.81;

    private final double mass;
    private final double height;

    public PotentialEnergy(double mass, double height) {
        super(EnergyType.POTENTIAL);

        if (!Double.isFinite(mass) || mass <= 0) {
            throw new InvalidEnergyParameterException(
                    "Масса должна быть больше нуля.");
        }

        if (!Double.isFinite(height) || height < 0) {
            throw new InvalidEnergyParameterException(
                    "Высота не может быть отрицательной.");
        }
        this.mass = mass;
        this.height = height;
    }

    public double calculatePotentialEnergy() {
        return mass * G * height;
    }

    @Override
    public double calculateEnergy() {
        return calculatePotentialEnergy();
    }

    @Override
    public String getDescription() {
        return "Потенциальная энергия: масса = " + mass
                + " кг, высота = " + height
                + " м, ускорение свободного падения = "
                + G + " м/с²";
    }

    @Override
    public String toString() {
        return super.toString()
                + ", масса = " + mass
                + ", высота = " + height
                + ", ускорение свободного падения = " + G;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;

        PotentialEnergy that = (PotentialEnergy) obj;

        return Double.compare(mass, that.mass) == 0
                && Double.compare(height, that.height) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), mass, height);
    }
}

