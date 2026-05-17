package baigioi1;

public class PartTimeEmployee extends Employee{
    private double baseSalary;
    private double workingHours;
    public PartTimeEmployee(int id, String name, double baseSalary, double workingHours) {
        super(id, name);
        this.baseSalary = baseSalary;
        this.workingHours = workingHours;
    }

    @Override
    public double calculateSalary() {
        return baseSalary * workingHours;
    }

}
