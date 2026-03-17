public class SalaryUtils {

    public static double calculateAnnualSalary(double monthlySalary) {
        if (monthlySalary < 0) {
            throw new IllegalArgumentException("Monthly salary cannot be negative.");
        }
        return monthlySalary * 12;
    }

    public static double calculateTax(double annualSalary) {
        if (annualSalary < 0) {
            throw new IllegalArgumentException("Annual salary cannot be negative.");
        }
        if (annualSalary < 10000) {
            return 0;
        } else if (annualSalary <= 30000) {
            return annualSalary * 0.10;
        } else {
            return annualSalary * 0.20;
        }
    }

    public static double calculateNetSalary(double annualSalary) {
        if (annualSalary < 0) {
            throw new IllegalArgumentException("Annual salary cannot be negative.");
        }
        return annualSalary - calculateTax(annualSalary);
    }

    public static double applyRaise(double currentSalary, double percentRaise) {
        if (currentSalary < 0) {
            throw new IllegalArgumentException("Current salary cannot be negative.");
        }
        if (percentRaise < 0 || percentRaise > 100) {
            throw new IllegalArgumentException("Percent raise must be between 0 and 100.");
        }
        return currentSalary * (1 + percentRaise / 100);
    }
}
