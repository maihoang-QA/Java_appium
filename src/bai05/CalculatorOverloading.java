package bai05;

public class CalculatorOverloading {

    public int sum2nums(int num1, int num2){
        return  num1+num2;
    }

    public int sum3nums(int num1, int num2, int num3){
        return  num1+num2+num3;
    }

    //Overloading: Thay đổi số lượng của các parameters truyền vào
    //Khác số lượng parameters
    //Hoặc cùng số lượng parameters nhưng khác kiểu
    public int sum(int num1, int num2, int num3){
        return  num1+num2+num3;
    }
    public int sum(int num1, int num2){
        return  num1+num2;
    }

    public int sum (int i){
        System.out.println("Example");
        return 0;
    }


    //Varagrs: Luôn đặt ở vị trí cuối_tức là những parameters còn lại
    public int sum(int...nums){
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        return sum;
    }

    public void doStha(String str, int a, int...args){
        System.out.println(str);//Teo
        System.out.println(a);//1

    }


    public static void main(String[] args) {
        CalculatorOverloading calculator = new CalculatorOverloading();
        calculator.sum(1);
        System.out.println(calculator.sum(1, 2, 3, 4));
        calculator.doStha("Teo", 1,2,3);
    }
}
