abstract class Employee {
    int employeeId;
    String employeeName;
    double basicSalary;

    Employee(int id, String name, double salary) {
        employeeId = id;
        employeeName = name;
        basicSalary = salary;
    }

    abstract double calculateSalary();

    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Basic Salary: " + basicSalary);
    }
}

class PermanentEmployee extends Employee {

    PermanentEmployee(int id, String name, double salary) {
        super(id, name, salary);
    }

    double calculateSalary() {
        double hra = 0.20 * basicSalary;
        double da = 0.40 * basicSalary;
        double pf = 0.12 * basicSalary;

        double gross = basicSalary + hra + da;
        double net = gross - pf;

        return net;
    }
}

class ContractEmployee extends Employee {

    ContractEmployee(int id, String name, double salary) {
        super(id, name, salary);
    }

    double calculateSalary() {
        return basicSalary + (0.10 * basicSalary);
    }
}
 class Main {
    public static void main(String[] args) {

        Employee e;

        e = new PermanentEmployee(101, "Rahul", 30000);

        e.display();
        System.out.println("Net Salary: " + e.calculateSalary());

        System.out.println();

        e = new ContractEmployee(102, "Aman", 25000);

        e.display();
        System.out.println("Net Salary: " + e.calculateSalary());
    }
}