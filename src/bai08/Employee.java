package bai08;

public abstract class Employee {
//abstract class ko nhất thiết pải chứa abstract method
// nhưng 1 abstract method nó phải tồn tại trong 1 abstract class
    protected abstract double getSalary();
    protected abstract double getSopportMoney();

    //trong 1 abstract class có thể có 1 none abstract method
    protected void doSth(){


    }
}
