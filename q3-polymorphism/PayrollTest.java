/*
 * Name: Ntremah Prince Obeng
 * Student ID: 22480146
 * Question: 3-Polymorphism
 */

public class PayrollTest {
    public static void main(String[] args) {

        Employee[] staff = {
                new Employee("Ama Mensah", "ST001", 5000),
                new HourlyEmployee("Kojo Asare", "ST002", 25, 180),
                new CommissionEmployee("Akosua Boateng", "ST003", 3000, 20000, 0.05),
                new Intern("Yaw Osei", "ST004")
        };

        System.out.println("----- STAFF PAYROLL SYSTEM -----");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.println("\n----- PAYROLL SUMMARY -----");

        System.out.printf("Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% Bonus for %s: GHS %.2f%n", staff[2].getName(), Payroll.calculateBonus(staff[2]));
        System.out.printf("15%% Bonus for %s: GHS %.2f%n", staff[2].getName(), Payroll.calculateBonus(staff[2], 15));

        System.out.println("\n----- EMPLOYEE DESCRIPTIONS -----");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }

        System.out.println("\n===== TEST COMPLETED =====");
    }
}
