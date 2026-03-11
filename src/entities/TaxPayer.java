package entities;

public class TaxPayer {
    private double salaryIncome;
    private double servicesIncome;
    private double capitalIncome;
    private double healthSpending;
    private double educationSpending;

    // Construtor
    public TaxPayer(double salaryIncome, double servicesIncome, double capitalIncome, double healthSpending, double educationSpending) {
        this.salaryIncome = salaryIncome;
        this.servicesIncome = servicesIncome;
        this.capitalIncome = capitalIncome;
        this.healthSpending = healthSpending;
        this.educationSpending = educationSpending;
    }

    //Getter e Setter
    public double getSalaryIncome() {
        return salaryIncome;
    }

    public void setSalaryIncome(double salaryIncome) {
        this.salaryIncome = salaryIncome;
    }

    public double getServicesIncome() {
        return servicesIncome;
    }

    public void setServicesIncome(double servicesIncome) {
        this.servicesIncome = servicesIncome;
    }

    public double getCapitalIncome() {
        return capitalIncome;
    }

    public void setCapitalIncome(double capitalIncome) {
        this.capitalIncome = capitalIncome;
    }

    public double getHealthSpending() {
        return healthSpending;
    }

    public void setHealthSpending(double healthSpending) {
        this.healthSpending = healthSpending;
    }

    public double getEducationSpending() {
        return educationSpending;
    }

    public void setEducationSpending(double educationSpending) {
        this.educationSpending = educationSpending;
    }

    // Métodos Especiais
    public double salaryTax() {
        double tax;
        double salary = getSalaryIncome() / 12;
        if (salary < 3000) {
            tax = 0;
        } else if (salary < 5000) {
            tax = 0.1;
        } else {
            tax = 0.2;
        }
        return tax * getSalaryIncome();
    }

    public double servicesTax() {
        double tax;
        if (getServicesIncome() > 0) {
            tax = 0.15;
        } else {
            tax = 0;
        }
        return tax * getServicesIncome();
    }

    public double capitalTax() {
        double tax;
        if (getCapitalIncome() > 0) {
            tax = 0.2;
        } else {
            tax = 0;
        }
        return tax * getCapitalIncome();
    }

    public double groosTax() {
        return salaryTax() + servicesTax() + capitalTax();
    }

    public double taxRebate() {
        double reductionGroosTax = groosTax() * 0.3;
        double reductionCost = getEducationSpending() + getHealthSpending();
        return Math.min(reductionGroosTax, reductionCost);
    }

    public double netTax() {
        return groosTax() - taxRebate();
    }

    // To String
    @Override
    public String toString() {
        return String.format("Imposto bruto total: %.2f", groosTax()) + "\n"
                + String.format("Abatimento: %.2f", taxRebate()) + "\n"
                + String.format("Imposto devido: %.2f", netTax()) + "\n"
                ;
    }

}
