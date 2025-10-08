package bai02;

import java.util.Arrays;

public class NoteBai02 {
    public static void main(String[] args) {
        int[] unsortedArr ={1,9,7,3};
        //2. Find min, max
        int minNum = Arrays.stream(unsortedArr).min().getAsInt();
        int maxNum = Arrays.stream(unsortedArr).max().getAsInt();

        System.out.printf("Min: %d\n", minNum);
        System.out.printf("Max: %d\n", maxNum);
    }
}
