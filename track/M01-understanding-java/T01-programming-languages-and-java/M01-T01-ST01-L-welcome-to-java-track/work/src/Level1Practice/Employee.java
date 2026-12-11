package Level1Practice;

public class Employee {
    long employeeID;
    String name;
    double monthlySalary;

    void calculateAnnualSalary() {
        double annualSalary = monthlySalary * 12;

        System.out.println("Employee Details");
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Employee Name: " + name);
        System.out.println("Monthly Salary: " + monthlySalary);
        System.out.println("Annual Salary: " + annualSalary);
    }

    public static void main(String[] args) {
        Employee p1 = new Employee();

        p1.employeeID = 67897L;
        p1.name = "Gavi";
        p1.monthlySalary = 250000.0;

        p1.calculateAnnualSalary();

    }

}
