package baigioi1;

public abstract class Employee {
    private int id;
    private String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public abstract double calculateSalary();
    void showInfo(){
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
    }
}
