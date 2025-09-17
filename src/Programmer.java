class Programmer extends Employee {
    int workHours;
    int hourlyRate;
    public Programmer(String name, int workHours, int hourlyRate) {
        super(name);
        this.workHours = workHours;
        this.hourlyRate = hourlyRate;
    }
    void displayInfo() {
        System.out.println("Name: " + name);
    }
    double calculateSalary() {
        return workHours * hourlyRate;
    }
}