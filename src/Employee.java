abstract class Employee {
    String name;

    public Employee(String name) {
        this.name = name;
    }

    void displayInfo() {
        System.out.println("Name: " + name);
    }
    abstract double calculateSalary();

    public static void main(String[] args) {
        Manager m1 = new Manager("Diane", 50000, 1000);
        m1.displayInfo();
        System.out.println("Manager Salary: " + m1.calculateSalary());
        Programmer p1 = new Programmer("Igihozo", 19, 5);
        p1.displayInfo();
        System.out.println("Salary: " + p1.calculateSalary());

    }
}