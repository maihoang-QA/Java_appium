package bai09;

public class Employee implements IEmployee, Comparable<Employee>{
    @Override
    public double getSalary() {
        return 0;
    }

    @Override
    public double getSupportSalary() {
        return 0;
    }

    @Override
    public int compareTo(Employee comparedEmployee) {
        Double diffSalary =  this.getSalary() - comparedEmployee.getSalary();
        return diffSalary.intValue();
    }




}
