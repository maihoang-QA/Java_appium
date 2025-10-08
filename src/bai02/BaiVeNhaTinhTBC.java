package bai02;

import java.util.Scanner;

public class BaiVeNhaTinhTBC {
    public static void main(String[] args) {
        //Nhập mảng số nguyên từ bàn phím
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập số nguyên: ");
        int n = scanner.nextInt();

        int trungbinhcong = 0;
        //khai báo mảng
        int[] array = new int[n];
        System.out.println("Nhập các phần tử của mảng");
        for (int i = 0; i<n; i++){
            System.out.println("Phần tử " +(i+1)+ ":");
            array[i] = scanner.nextInt();
            trungbinhcong += array[i];
        }
        int tong = trungbinhcong;
        System.out.println("Sum: " +tong);

        // In ra mảng đã nhập
        System.out.println("Mảng bạn vừa nhập là: ");
        for (int i = 0; i<n; i++){
            System.out.println(array[i] + "");
        }

        System.out.println("Trung bình cộng các số của mảng: " +tong/n);
    }
}
