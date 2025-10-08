package bai02;

public class ForLoopExercise {

    //Input a number

    //3

    // ***

    //**

    //*
    public static void main(String[] args) {
        int inputNumber = 9;
        //--giam dan con so nhap vao, moi lan 1 don vi
        for (;inputNumber>0;inputNumber--){
            System.out.println(inputNumber);
            for(int startIndex = 1; startIndex <= inputNumber; startIndex++){
                System.out.print("*");
            }
            System.out.println();
        }


    }
}
