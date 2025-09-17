class Manager extends Employee {
    double baseSalary;
    double bonus;
    public Manager(String name, double baseSalary, double bonus) {
        super(name);
        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }
    @Override
    void displayInfo() {
        System.out.println("Name: " + name);
    }
    @Override
    double calculateSalary() {
        return baseSalary + bonus;
    }
}