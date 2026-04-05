public class Employee {
    // ATTRIBUTE
    private String name;
    private double salary;

    // CONSTRUCTOR
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // GETTER
    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    // toString METHOD
    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}