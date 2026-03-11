// 1. The Base Class (The Parent)
class Employee {
    String name;
    int id;

    // Constructor to set up the basic employee details
    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // A method to show the details
    public void displayInfo() {
        System.out.println("Employee ID: " + id + " | Name: " + name);
    }
}

// 2. The Subclass (The Child that inherits from Employee)
class FullTimeEmployee extends Employee {
    double salary;

    // Constructor for the full-time employee
    public FullTimeEmployee(String name, int id, double salary) {
        super(name, id); // This magic word calls the parent's constructor!
        this.salary = salary;
    }

    // Upgrading the display method to include salary
    @Override
    public void displayInfo() {
        super.displayInfo(); // Shows the basic info
        System.out.println("Salary: $" + salary);
    }
}

// 3. The Main Class to run the program
public class EmployeeManagement {
    public static void main(String[] args) {
        System.out.println("--- Company Database ---");
        
        // Creating a new full-time employee
        FullTimeEmployee emp1 = new FullTimeEmployee("Alex", 101, 65000.00);
        
        // Displaying their information
        emp1.displayInfo();
    }
}