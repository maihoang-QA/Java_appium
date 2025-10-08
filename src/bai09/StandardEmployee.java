package bai09;

public class StandardEmployee extends Employee{
    @Override
    public double getSalary() {
        return 30000;
    }

    @Override
    public double getSupportSalary() {
        return 5000;
    }
}
