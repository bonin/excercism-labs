public class SalaryCalculator {
    private double baseSalary = 1000.00;
    private double salaryCap = 2000.00;
    
    public double salaryMultiplier(int daysSkipped) {
        double multiplier = daysSkipped < 5 ? 1.00 : 0.85;
        
        return multiplier;
    }

    public int bonusMultiplier(int productsSold) {
        int bonusMultiplier = productsSold >= 20 ? 13 : 10;
        
        return bonusMultiplier;
    }

    public double bonusForProductsSold(int productsSold) {
        double bonusMultiplier = bonusMultiplier(productsSold);
        return ( bonusMultiplier * productsSold );
    }

    public double finalSalary(int daysSkipped, int productsSold) {
        double salaryMultiplier = salaryMultiplier(daysSkipped);
        double salary = salaryMultiplier * baseSalary;
        double productBonus = bonusForProductsSold(productsSold);

        double finalSalary = salary + productBonus > salaryCap ? 2000.00 : salary + productBonus;

        return finalSalary;
    } 
}
