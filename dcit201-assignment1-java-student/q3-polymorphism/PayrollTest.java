// Name: Kumi Kingsford
// Student ID: 22482205
// Question 3: Polymorphism - Test Program

public class PayrollTest {
    public static void main(String[] args) {
        System.out.println("=== STAFF PAYROLL TEST ===\n");
        
        // Create array of different employee types
        Employee[] staff = new Employee[4];
        
        staff[0] = new Employee("Dr. Mensah", "SAL001", 8000);
        staff[1] = new HourlyEmployee("Akosua Boateng", "HOU001", 50, 180);
        staff[2] = new CommissionEmployee("Kwame Nkrumah", "COM001", 3000, 50000, 0.05);
        staff[3] = new Intern("Esi Quarshie", "INT001");
        
        System.out.println("Employee Details:");
        System.out.println("=".repeat(70));
        for (Employee employee : staff) {
            System.out.println(employee);
        }
        System.out.println("=".repeat(70));
        System.out.println();
        
        // Calculate total payroll
        double total = Payroll.totalPayroll(staff);
        System.out.printf("Total Payroll: GHS %.2f\n\n", total);
        
        // Test bonus calculations (using first employee)
        Employee testEmployee = staff[1];
        System.out.println("Bonus Calculations for " + testEmployee.getName() + ":");
        System.out.printf("Default 10%% bonus: GHS %.2f\n", Payroll.calculateBonus(testEmployee));
        System.out.printf("Custom 15%% bonus: GHS %.2f\n", Payroll.calculateBonus(testEmployee, 15));
        System.out.println();
        
        // Describe each employee
        System.out.println("Employee Descriptions:");
        System.out.println("-".repeat(70));
        for (Employee employee : staff) {
            Payroll.describe(employee);
        }
    }
}
