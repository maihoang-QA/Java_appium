package company;

import java.util.Arrays;
import java.util.List;

public class SalaryCaculator {

    public static  double getTotalSalaries(List<Employee> employees){
        double totalSalaries = 0.0;

        for (Employee employee : employees) {
            totalSalaries = totalSalaries +employee.getSalary();
        }


        return totalSalaries;

    }

    public static void main(String[] args) {
        CEO ceo = new CEO();
        Manager manager = new Manager();
        StandarEmployee standarEmployee = new StandarEmployee();

        //Nếu ở hàm main, mún truy cập tới getTotalSalaries() trong cùng class thì pải khởi tạo instance của class đó
       // SalaryCaculator salary = new SalaryCaculator();
        //salary.getTotalSalaries();
        //Nếu ko muốn khởi tạo thì pải thêm static vào hàm getTotalSalaries()

        double totalSalaries = SalaryCaculator.getTotalSalaries(Arrays.asList(ceo,manager,standarEmployee));

        System.out.printf("Total monthyly Salary: %f", totalSalaries);
    }
}
