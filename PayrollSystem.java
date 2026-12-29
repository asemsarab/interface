
import java.time.LocalDate;
import java.util.*;

// ==========================================
// 1. INTERFACE: Taxable
// واجهة حساب الضرائب
// ==========================================

interface Taxable {

double TAX_RATE = 0.15;

double calculateTax();
}

// ==========================================
// 2. INTERFACE: BonusCalculable
// واجهة حساب المكافآت
// ==========================================

interface BonusCalculable {

double calculateBonus(double performanceScore);
}

// ==========================================
// 3. ABSTRACT CLASS: Employee
// تطبيق الواجهات الثلاث
// Encapsulation + Comparable
// ==========================================

abstract class Employee implements
Comparable<Employee>, Taxable, BonusCalculable {

private String id;
private String name;
protected double baseSalary;
private LocalDate joinDate;

// Constructor
public Employee(String id, String name,
                double baseSalary, LocalDate joinDate) {

    this.id = id;
    this.name = name;
    this.baseSalary = baseSalary;
    this.joinDate = joinDate;
}

// Abstract Method
public abstract double calculateNetSalary();

// Calculate Tax
@Override
public double calculateTax() {

    return calculateNetSalary() * TAX_RATE;
}

// Comparable: Sort by Net Salary (Descending)
@Override
public int compareTo(Employee other) {

    return Double.compare(
            other.calculateNetSalary(),
            this.calculateNetSalary()
    );
}

// Getters
public String getId() {
    return id;
}

public String getName() {
    return name;
}

public double getBaseSalary() {
    return baseSalary;
}

public LocalDate getJoinDate() {
    return joinDate;
}

// toString Method
@Override
public String toString() {

    return "ID: " + id
            + " | Name: " + name
            + " | Net Salary: " + calculateNetSalary()
            + " | Join Date: " + joinDate;
}
}

// ==========================================
// 4. CLASS: FullTimeEmployee
// Inheritance + Method Overriding
// ==========================================

class FullTimeEmployee extends Employee {

private double allowance;

// Constructor
public FullTimeEmployee(String id, String name,
                        double baseSalary,
                        LocalDate joinDate,
                        double allowance) {

    super(id, name, baseSalary, joinDate);

    this.allowance = allowance;
}

// Calculate Net Salary
@Override
public double calculateNetSalary() {

    return baseSalary + allowance;
}

// Calculate Bonus: 10% of Base Salary
@Override
public double calculateBonus(double performanceScore) {

    return baseSalary * 0.10 * performanceScore;
}
}

// ==========================================
// 5. CLASS: ContractorEmployee
// Inheritance + Method Overriding
// ==========================================

class ContractorEmployee extends Employee {

private int hourlyRate;
private int hoursWorked;

// Constructor
public ContractorEmployee(String id, String name,
                          LocalDate joinDate,
                          int hourlyRate,
                          int hoursWorked) {

    super(id, name, 0, joinDate);

    this.hourlyRate = hourlyRate;
    this.hoursWorked = hoursWorked;
}

// Calculate Net Salary
@Override
public double calculateNetSalary() {

    return hourlyRate * hoursWorked;
}

// Calculate Bonus: $500 if Performance > 4.0
@Override
public double calculateBonus(double performanceScore) {

    if (performanceScore > 4.0) {
        return 500;
    }

    return 0;
}
}

// ==========================================
// 6. CLASS: PayrollSystem
// Main Method + Polymorphism
// ==========================================

public class PayrollSystem {

public static void main(String[] args) {

    // 1. Create Employee List
    // Polymorphism

    List<Employee> employees = new ArrayList<>();


    // 2. Create Different Employees

    Employee e1 = new FullTimeEmployee(
            "101", "Ahmed",
            5000,
            LocalDate.of(2022, 5, 10),
            1000
    );

    Employee e2 = new ContractorEmployee(
 "102", "Mohamed",
            LocalDate.of(2023, 3, 15),
            50, 160
    );

    Employee e3 = new FullTimeEmployee(
            "103", "Ali",
            6000,
            LocalDate.of(2021, 1, 20),
            1500
    );

    Employee e4 = new ContractorEmployee(
            "104", "Omar",
            LocalDate.of(2024, 6, 10),
            40, 120
    );


    // Add Employees to List

    employees.add(e1);
    employees.add(e2);
    employees.add(e3);
    employees.add(e4);


    // 3. Store Performance Scores

    Map<Employee, Double> scores = new HashMap<>();

    scores.put(e1, 4.5);
    scores.put(e2, 4.2);
    scores.put(e3, 3.5);
    scores.put(e4, 4.8);


    // 4. Sort Using Comparable
    // Collections.sort()
    // Highest Salary to Lowest Salary

    Collections.sort(employees);

    System.out.println("=== Employees Sorted By Salary ===");

    for (Employee emp : employees) {

        System.out.println(emp);
    }


    // 5. Sort Using Custom Comparator
    // Sort Employees by Join Date
    // Oldest to Newest

    Comparator<Employee> joinDateComparator =
            new Comparator<Employee>() {

        @Override
        public int compare(Employee e1, Employee e2) {

            return e1.getJoinDate().compareTo(
                    e2.getJoinDate()
            );
        }
    };

    Collections.sort(employees, joinDateComparator);

    System.out.println("\n=== Employees Sorted By Join Date ===");

    for (Employee emp : employees) {

        System.out.println(emp);
    }


    // 6. Calculate Total Taxes and Bonuses

    double totalTax = 0;
    double totalBonus = 0;

    for (Employee emp : employees) {

        // Calculate Tax
        totalTax += emp.calculateTax();

        // Calculate Bonus
        totalBonus += emp.calculateBonus(
                scores.get(emp)
        );
    }


    // 7. Display Final Payroll Report

    System.out.println("\n=== Payroll Summary ===");

    System.out.println("Total Employees: " + employees.size());

    System.out.println("Total Taxes: " + totalTax);

    System.out.println("Total Bonuses: " + totalBonus);

}
}
