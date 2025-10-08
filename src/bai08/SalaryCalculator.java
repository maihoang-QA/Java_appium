package bai08;

import company.StandarEmployee;

import java.util.ArrayList;
import java.util.List;

public class SalaryCalculator {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        Employee ceo = new CEO();
        Employee manager = new Manager();
        Employee standarEmployee = new StandardEmp();
        standarEmployee = new Manager(); //Tính đa hình-Polymorphism (vừa kế thừa vừa override lại nó trong 1 abstraction collection)

        employees.add(ceo);
        employees.add(manager);
        employees.add(standarEmployee);
        System.out.println(getTotalSalaries(employees));
    }

        static double getTotalSalaries(List<Employee> employees){
            double totalSalaries = 0.0;
            for (Employee employee : employees) {
                totalSalaries = totalSalaries +employee.getSalary() + employee.getSopportMoney();
            }

            return totalSalaries;

        }

    }

