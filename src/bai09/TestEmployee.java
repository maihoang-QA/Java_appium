package bai09;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class TestEmployee {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Manager());
        employees.add(new StandardEmployee());

        Collections.sort(employees);

        for (int empIndx = 0; empIndx < employees.size(); empIndx++){
            System.out.println(employees.get(empIndx).getSalary());
        }
    }
}
