package practice7.model;

import java.util.Objects;

import practice7.exception.InvalidEnergyParameterException;

public class SpringEnergy extends EnergyCalculator {

    private final double stiffness;
    private final double deformation;

    public SpringEnergy(double stiffness, double deformation) {
        super(EnergyType.SPRING);

        if (!Double.isFinite(stiffness) || stiffness <= 0) {
            throw new InvalidEnergyParameterException(
                    "Жёсткость должна быть больше нуля.");
        }

        if (!Double.isFinite(deformation) || deformation < 0) {
            throw new InvalidEnergyParameterException(
                    "Деформация не может быть отрицательной.");
        }
        this.stiffness = stiffness;
        this.deformation = deformation;
    }

    public double calculateSpringEnergy() {
        return stiffness * deformation * deformation / 2;
    }

    @Override
    public double calculateEnergy() {
        return calculateSpringEnergy();
    }

    @Override
    public String getDescription() {
        return "Энергия пружины: жёсткость = " + stiffness
                + " Н/м, деформация = " + deformation + " м";
    }

    @Override
    public String toString() {
        return super.toString()
                + ", жёсткость = " + stiffness
                + ", деформация = " + deformation;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;

        SpringEnergy that = (SpringEnergy) obj;

        return Double.compare(stiffness, that.stiffness) == 0
                && Double.compare(deformation, that.deformation) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), stiffness, deformation);
    }
}
