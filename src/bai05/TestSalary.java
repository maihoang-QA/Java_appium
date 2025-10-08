package bai05;

import java.util.*;

public class TestSalary {

    public static void main(String[] args) {
        int sum  = 0;
        CEO salaryCEO = new CEO(20);
        Manager salaryManager = new Manager(15);
        Employees salary1 = new Employees(12);
        Employees salary2 = new Employees(11);
        Employees salary3 = new Employees(10);
        Employees salary4 = new Employees(9);
        Employees salary5 = new Employees(8);

        List<Integer> salaryCom = new ArrayList<>();
        salaryCom.add(salaryCEO.getSalaryCEO());
        salaryCom.add(salaryManager.getSalaryManager());
        salaryCom.add(salary1.getSalaryEmployees());
        salaryCom.add(salary2.getSalaryEmployees());
        salaryCom.add(salary3.getSalaryEmployees());
        salaryCom.add(salary4.getSalaryEmployees());
        salaryCom.add(salary5.getSalaryEmployees());

        for (Integer i : salaryCom) {
            sum += i;
        }

        System.out.println("Tổng lương:" +sum);

    }
}

