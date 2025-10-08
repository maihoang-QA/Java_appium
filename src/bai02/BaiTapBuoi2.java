package bai02;

import java.util.Scanner;

public class BaiTapBuoi2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập số cần tính giai thừa
        System.out.print("Nhập một số nguyên dương: ");
        int n = scanner.nextInt();

        long giaiThua = 1;

        // Tính giai thừa bằng vòng lặp for
        for (int i = 1; i <= n; i++) {
            giaiThua *= i;
            //giaiThua = giaiThua *i
        }

        // In kết quả
        System.out.println("Giai thừa của " + n + " là: " + giaiThua);
    }

}

/* Lúc bắt đầu, giaiThua = 1.
Ở lần lặp đầu tiên (khi i = 1), giaiThua *= 1 → giaiThua = 1 * 1 = 1.
Lần lặp thứ hai (khi i = 2), giaiThua *= 2 → giaiThua = 1 * 2 = 2.
Lần lặp thứ ba (khi i = 3), giaiThua *= 3 → giaiThua = 2 * 3 = 6.
Lần lặp thứ tư (khi i = 4), giaiThua *= 4 → giaiThua = 6 * 4 = 24.
Lần lặp thứ năm (khi i = 5), giaiThua *= 5 → giaiThua = 24 * 5 = 120. */
