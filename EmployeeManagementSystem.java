import java.util.Scanner;

interface Payable {
    double calculateTotalSalary();
}

class Person {
    protected String name;

    Person(String name) {
        this.name = name;
    }
}

class Employee extends Person implements Payable {
    int id;
    double baseSalary, bonus;

    Employee(int id, String name, double sal, double bonus) {
        super(name);
        this.id = id;
        this.baseSalary = sal;
        this.bonus = bonus;
    }

    public double calculateTotalSalary() {
        return baseSalary + bonus;
    }

    void displayDetails() {
        System.out.println(id + " : " + name + " : ₹" +
                           calculateTotalSalary());
    }

    void displayDetails(String currency) {
        System.out.println(id + " : " + name + " : " +
                           currency + calculateTotalSalary());
    }
}

class SalaryCalculatorThread extends Thread {
    Employee[] employees;

    SalaryCalculatorThread(Employee[] employees) {
        this.employees = employees;
    }

    public void run() {
        double total = 0;

        for (Employee emp : employees)
            total += emp.calculateTotalSalary();

        double avg = employees.length > 0 ?
                     total / employees.length : 0;

        System.out.println("Worker Average: ₹" + avg);
    }
}

public class EmployeeManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter number of employees: ");
            int n = sc.nextInt();

            Employee[] employees = new Employee[n];

            for (int i = 0; i < n; i++) {
                System.out.println("Enter ID, Name, Salary and Bonus:");

                int id = sc.nextInt();
                String name = sc.next();
                double salary = sc.nextDouble();
                double bonus = sc.nextDouble();

                if (salary < 0 || bonus < 0)
                    throw new IllegalArgumentException("Negative values!");

                employees[i] = new Employee(id, name, salary, bonus);
            }

            double totalPayroll = 0;

            System.out.println("\nEmployee Details:");

            for (Employee emp : employees) {
                emp.displayDetails();
                totalPayroll += emp.calculateTotalSalary();
            }

            double avg = n > 0 ? totalPayroll / n : 0;

            System.out.println("Total Payroll: ₹" + totalPayroll);
            System.out.println("Average Salary: ₹" + avg);

            SalaryCalculatorThread t =
                new SalaryCalculatorThread(employees);

            t.start();
            t.join();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
