class Employee implements Cloneable {
    private String name;
    private int age;
    private double salary;
    
    // Constructor
    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }
    
    // Getters and Setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public double getSalary() {
        return salary;
    }
    
    public void setSalary(double salary) {
        this.salary = salary;
    }
    
    // Override clone method
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
    
    // Display employee details
    public void display() {
        System.out.println("Name: " + name + ", Age: " + age + ", Salary: " + salary);
    }
}

public class EmployeeCloneTest {
    public static void main(String[] args) {
        try {
            // Create original employee object
            Employee original = new Employee("John Doe", 30, 50000.0);
            
            // Create clone of the employee
            Employee clone = (Employee) original.clone();
            
            System.out.println("Original Employee (before changes):");
            original.display();
            System.out.println("Cloned Employee (before changes):");
            clone.display();
            
            // Change properties of original object
            original.setName("Jane Smith");
            original.setAge(35);
            original.setSalary(60000.0);
            
            System.out.println("\nAfter changing original object:");
            System.out.println("Original Employee:");
            original.display();
            System.out.println("Cloned Employee:");
            clone.display();
            
            // Observation
            System.out.println("\nObservation:");
            System.out.println("Changes to original object do NOT affect the cloned object.");
            System.out.println("This is because we used shallow cloning (default clone method).");
            
        } catch (CloneNotSupportedException e) {
            System.out.println("Cloning not supported: " + e.getMessage());
        }
    }
}