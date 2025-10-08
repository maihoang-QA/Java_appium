package bai01;

import java.util.Scanner;

public class bai01 {
    public static void main(String[] args) {
        //lắng nghe từ bàn phím user
        Scanner scanner = new Scanner(System.in);
        //mời user nhập từ bàn phím
        System.out.println("Please enter a number: ");

        int inputNumber = scanner.nextInt();
        boolean isEvenNumber = (inputNumber %2 ==0);
        if (isEvenNumber){
            System.out.printf("The number %d is a even number!", inputNumber);
        }else {
            System.out.printf("The number %d is a odd number!", inputNumber);
        }
        System.out.println("See you next time!");
}
}
