package bai11;

import java.util.Scanner;

import static com.sun.xml.internal.ws.policy.privateutil.PolicyUtils.IO.closeResource;

public class Canculator {
    public static double division(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Second number is Zero");
        }
        return a / b;
    }

    static double calculator() {
        System.out.println("Please input numbers!");
        Scanner scanner = new Scanner(System.in);
        System.out.println("1st num: ");
        int firstNum = scanner.nextInt();
        System.out.println("2st num: ");
        int secondNum = scanner.nextInt();

        return division(firstNum, secondNum);
    }

    public static void main(String[] args) {
        double result = 0.0;
        boolean hasErr = false;

        try {
            System.out.println(1/0);
        } catch (Exception e) {
            hasErr = true;
            e.printStackTrace();
        }finally {
            closeResource(hasErr);
        }


    }

    private static void closeResource(boolean hasErr) {
        if (hasErr){
            System.out.println("Excecuting command to stop all servers");
        }else {
            System.out.println("Closing the session");
        }
    }
}

