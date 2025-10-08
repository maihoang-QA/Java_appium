package bai02;

import java.util.Scanner;

public class MultipleIfElse {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input your age: ");
        int userAge = scanner.nextInt();
        
        if (userAge<18){
            System.out.println("Khong ban bia ruou");
        } else if (userAge>=18 && userAge <=55) {
            System.out.println("OK");
        } else {
            System.out.println("2 chai bia");

        }
    }
}
