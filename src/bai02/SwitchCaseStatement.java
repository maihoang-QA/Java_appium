package bai02;

public class SwitchCaseStatement {

    public static void main(String[] args) {
//        int currentNum = 1;
//        switch (currentNum) {
//            case 1:
//                System.out.println("Giai nhat");
//                break;
//
//            case 2:
//                System.out.println("Giai nhi");
//                break;
//
//            case 3:
//                System.out.println("Giai ba");
//                break;
//
//            default:
//                System.out.println("Chuc ban may man lan sau!");
//        }
//        System.out.println("Out of Switch Statement!");
//    }
        int currentDay =9;
        boolean isDayInRange = currentDay>=2 && currentDay <=8;

        if (isDayInRange){
            switch (currentDay){
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    System.out.println("Weekdays");
                    break;
                default:
                    System.out.println("Weekend!");
            }
        }else {
            System.out.println("Nhap lui roi...");
        }
    }
}
