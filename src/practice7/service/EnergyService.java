package practice7.service;

import practice7.exception.EnergyCalculationException;
import practice7.model.EnergyCalculator;
import practice7.model.EnergyResult;

public class EnergyService {

    public EnergyResult calculate(EnergyCalculator calculator)
            throws EnergyCalculationException {
        double energy = calculator.calculateEnergy();

        if (!Double.isFinite(energy)) {
            throw new EnergyCalculationException(
                    "Результат расчёта не является конечным числом."
            );
        }
        try {
            return new EnergyResult(
                    calculator.getName(),
                    calculator.getType(),
                    energy
            );
        } catch (IllegalArgumentException e) {
            throw new EnergyCalculationException(
                    "Ошибка при создании результата расчёта: " + e.getMessage()
            );
        }
    }

}
