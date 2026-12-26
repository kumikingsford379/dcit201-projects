// Name: Kumi Kingsford
// Student ID: 22482205
// Question 3: Polymorphism

public class Payroll {
    
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee employee : staff) {
            total += employee.calculatePay();
        }
        return total;
    }
    
    // Overloaded method with default 10% bonus
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }
    
    // Overloaded method with custom percentage
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }
    
    public static void describe(Employee e) {
        if (e instanceof HourlyEmployee) {
            HourlyEmployee he = (HourlyEmployee) e;
            System.out.printf("%s worked %.1f hours\n", e.getName(), he.getHoursWorked());
        } else if (e instanceof CommissionEmployee) {
            CommissionEmployee ce = (CommissionEmployee) e;
            System.out.printf("%s sold GHS %.2f worth of products\n", e.getName(), ce.getSalesTotal());
        } else {
            System.out.printf("%s is on a fixed amount\n", e.getName());
        }
    }
}
