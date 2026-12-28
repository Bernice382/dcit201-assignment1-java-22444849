

// Name: Bernice Ganyo
// Student ID: 22444849
// Question 3: Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Kofi Mensah", "ST001", 4000.00),
            new HourlyEmployee("Ama Boateng", "ST002", 25.00, 170),
            new CommissionEmployee("Yaw Asare", "ST003", 2000.00, 10000.00, 0.05),
            new Intern("Akosua Owusu", "ST004")
        };

        System.out.println("===== STAFF PAYROLL =====");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.println("\nTotal Payroll: GHS "
                + String.format("%.2f", Payroll.totalPayroll(staff)));

        System.out.println("\n===== BONUS CALCULATIONS =====");

        System.out.println("10% Bonus: GHS "
                + String.format("%.2f", Payroll.calculateBonus(staff[0])));

        System.out.println("15% Bonus: GHS "
                + String.format("%.2f", Payroll.calculateBonus(staff[0], 15)));

        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}