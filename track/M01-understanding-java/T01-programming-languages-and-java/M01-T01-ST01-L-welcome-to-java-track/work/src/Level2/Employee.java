package Level2;

public class Employee {
    String name;
    double salary;

    void updateSalary(double salary) {
        this.salary = salary;
    }

    void displayEmployyeDetails() {
        System.out.println("Employee Salary Details ");
        System.out.println("Name : " + name);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee();

        e1.name = "Gavi";
        e1.salary = 10000;

        e1.updateSalary(20000);
        e1.displayEmployyeDetails();

    }

}
