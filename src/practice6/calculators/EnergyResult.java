package practice6.calculators;

public record EnergyResult(
        String name,
        EnergyType type,
        double energy
) implements Comparable<EnergyResult> {

    @Override
    public int compareTo(EnergyResult other) {
        return Double.compare(this.energy, other.energy);
    }

    public String getDescription() {
        return switch (type) {
            case KINETIC -> "Энергия движения тела";
            case POTENTIAL -> "Энергия положения тела";
            case SPRING -> "Энергия упругой деформации";
        };
    }
}
