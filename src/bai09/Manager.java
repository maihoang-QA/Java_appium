package bai09;

public class Manager extends Employee{
    @Override
    public double getSalary() {
        return 50000;
    }

    @Override
    public double getSupportSalary() {
        return 3000;
    }
}
