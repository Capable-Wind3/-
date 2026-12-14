package practice6.calculators;

import java.util.Objects;

public abstract class EnergyCalculator implements Comparable<EnergyCalculator>{

    private final EnergyType type;

    public EnergyCalculator(EnergyType type) {
        this.type = Objects.requireNonNull(type);
    }

    public EnergyType getType(){
        return type;
    }

    public String getName() {
        return type.getDescription();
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
        return "Тип энергии: " + type.getDescription();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        EnergyCalculator that = (EnergyCalculator) obj;
        return Objects.equals(type, that.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), type);
    }
}
