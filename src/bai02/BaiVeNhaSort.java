package bai02;

import java.util.Arrays;
import java.util.Scanner;

public class BaiVeNhaSort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập số phần tử của mảng: ");
        int n = scanner.nextInt();
        int[] array = new int[n];
        System.out.println("Mảng số nguyên nhập vào là: ");
        for (int i = 0; i < n; i++) {
            System.out.println("số nguyên thứ" + (i + 1) + ":");
            array[i] = scanner.nextInt();
        }
        System.out.println("Mảng số nguyên gồm các số: ");
        for (int i = 0; i < n; i++) {
            System.out.println(array[i] + "");
        }
        // Sắp xếp mảng theo thứ tự tăng dần
        Arrays.sort(array);

        // In ra mảng đã sắp xếp
        System.out.println("Mảng sau khi sắp xếp (tăng dần): ");
        for (int num : array) {
            System.out.print(num + " ");
        }
    }
    }

