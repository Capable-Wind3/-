package practice8.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import com.fasterxml.jackson.annotation.JsonIgnore;

public record EnergyResult(
        String name,
        EnergyType type,
        double energy
) implements Comparable<EnergyResult> {

    public EnergyResult {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Название результата не должно быть пустым."
            );
        }

        if (type == null) {
            throw new IllegalArgumentException(
                    "Тип энергии не должен быть пустым."
            );
        }

        if (!Double.isFinite(energy) || energy < 0) {
            throw new IllegalArgumentException(
                    "Энергия должна быть конечным неотрицательным числом."
            );
        }
    }

    @Override
    public int compareTo(EnergyResult other) {
        return Double.compare(this.energy, other.energy);
    }

    @JsonIgnore
    public String getDescription() {
        return switch (type) {
            case KINETIC -> "Энергия движения тела";
            case POTENTIAL -> "Энергия положения тела";
            case SPRING -> "Энергия упругой деформации";
        };
    }
}
