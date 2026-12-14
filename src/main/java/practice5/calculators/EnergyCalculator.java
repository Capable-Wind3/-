package practice5.calculators;

import java.util.Objects;

public abstract class EnergyCalculator implements Comparable<EnergyCalculator>{

    private final String name;

    public EnergyCalculator(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double calculateEnergy();

    public abstract String getDescription();

    @Override
    public int compareTo(EnergyCalculator other) {
        return Double.compare(
                this.calculateEnergy(),
                other.calculateEnergy()
        );
    }

    @Override
    public String toString() {
        return "Тип энергии: " + name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        EnergyCalculator that = (EnergyCalculator) obj;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), name);
    }
}
