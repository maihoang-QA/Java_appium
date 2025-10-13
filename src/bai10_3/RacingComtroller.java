package bai10_3;

public class RacingComtroller {
    public static void main(String[] args) {
        Tiger tiger = new Tiger();
        Bird bird = new Bird();

        //Một logic nào đó xuất hiện mình sẽ change behavior
        if (System.getenv("revert") != null && System.getenv("revert").equals("true"))

        bird.disableFlyBehavior(); //trả về false
        //Note: Strategy Design Pattern cho phép đổi behavior của đối tượng lúc Runtime lun

        System.out.println(tiger.getClass().getSimpleName() + ": " +tiger.isRaceApplicable());
        System.out.println(bird.getClass().getSimpleName() + ": " +bird.isRaceApplicable());
    }
}
