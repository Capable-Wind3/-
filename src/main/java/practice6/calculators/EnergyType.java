package practice6.calculators;

public enum EnergyType {
    KINETIC("Кинетическая энергия", "E = mv² / 2"),
    POTENTIAL("Потенциальная энергия", "E = mgh"),
    SPRING("Энергия упругой деформации", "E = kx² / 2");

    private final String description;
    private final String formula;

    EnergyType(String description, String formula) {
        this.description = description;
        this.formula = formula;
    }

    public String getDescription() {
        return description;
    }

    public String getFormula() {
        return formula;
    }

    public String getExplanation() {
        return switch (this) {
            case KINETIC -> "Энергия движения тела";
            case POTENTIAL -> "Энергия положения тела";
            case SPRING -> "Энергия деформированной пружины";
        };
    }
}

