package bai02;

import java.util.Scanner;

public class BaiVeNhaTimMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Số nguyên nhập vào: ");
        int n = scanner.nextInt();
        int[] array = new int[n];
        System.out.println("Nhập các phần tử của mảng");
        for (int i = 0; i<n;i++){
            System.out.println("Nhập phần tử" +(i+1)+ ":");
            array[i] = scanner.nextInt();
        }
        System.out.println("Mảng đã nhập là: ");
        for (int i = 0; i<n; i++){
            System.out.println(array[i]+ "");
        }

        int max = array[0];
        for (int i = 0; i<n; i++){
            if (array[i]>max){
                max = array[i];
            }
        }
        System.out.println("Số lớn nhất là: " +max);
    }


}
