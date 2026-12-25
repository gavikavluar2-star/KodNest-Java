package Projectpractice;

public class Employee {
    int empId;
    String name;
    double salary;

    Employee(int empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }

    double calculateAnnualSalary() {
        return salary * 12;
    }

    void displayDetails() {
        System.out.println("Employee Salary Details");
        System.out.println("-------------------------");
        System.out.println("Employye Id: " + empId);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Annual Salary: " + calculateAnnualSalary());
        System.out.println("--------------------------");
    }

    public static void main(String[] args) {
        Employee e1 = new Employee(201, "Gavi", 30000.00);
        Employee e2 = new Employee(300, "Madhu", 35000.00);

        e1.displayDetails();
        e2.displayDetails();
    }
}
