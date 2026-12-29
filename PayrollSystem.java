
import java.time.LocalDate;
import java.util.*;




interface Taxable {

double TAX_RATE = 0.15;

double calculateTax();
}



interface BonusCalculable {

double calculateBonus(double performanceScore);
}



abstract class Employee implements
Comparable<Employee>, Taxable, BonusCalculable {

private String id;
private String name;
protected double baseSalary;
private LocalDate joinDate;


public Employee(String id, String name,
                double baseSalary, LocalDate joinDate) {

    this.id = id;
    this.name = name;
    this.baseSalary = baseSalary;
    this.joinDate = joinDate;
}


public abstract double calculateNetSalary();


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


@Override
public String toString() {

    return "ID: " + id
            + " | Name: " + name
            + " | Net Salary: " + calculateNetSalary()
            + " | Join Date: " + joinDate;
}
}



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


@Override
public double calculateNetSalary() {

    return baseSalary + allowance;
}


@Override
public double calculateBonus(double performanceScore) {

    return baseSalary * 0.10 * performanceScore;
}
}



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



public class PayrollSystem {

public static void main(String[] args) {

  

    List<Employee> employees = new ArrayList<>();


  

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


   

    employees.add(e1);
    employees.add(e2);
    employees.add(e3);
    employees.add(e4);


 

    Map<Employee, Double> scores = new HashMap<>();

    scores.put(e1, 4.5);
    scores.put(e2, 4.2);
    scores.put(e3, 3.5);
    scores.put(e4, 4.8);


  

    Collections.sort(employees);

    System.out.println("=== Employees Sorted By Salary ===");

    for (Employee emp : employees) {

        System.out.println(emp);
    }


   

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



    double totalTax = 0;
    double totalBonus = 0;

    for (Employee emp : employees) {

      
        totalTax += emp.calculateTax();

        // Calculate Bonus
        totalBonus += emp.calculateBonus(
                scores.get(emp)
        );
    }


   

    System.out.println("\n=== Payroll Summary ===");

    System.out.println("Total Employees: " + employees.size());

    System.out.println("Total Taxes: " + totalTax);

    System.out.println("Total Bonuses: " + totalBonus);

}
}
