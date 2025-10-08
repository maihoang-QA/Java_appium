package bai08;

public class StandardEmp extends Employee{

    @Override
    protected double getSalary(){
        return 30000;
    }

    @Override
    protected double getSopportMoney(){
        return 5000;
    }
}
