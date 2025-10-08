package bai10_1;

public class RacingController {

    public static void main(String[] args) {

        Tiger tiger = new Tiger();
        Bird  bird = new Bird();

        if (System.getenv("revert") != null && System.getenv("revert").equals("true"))
        bird.disableBehavior();

        System.out.println(tiger.getClass().getSimpleName() + ": " + tiger.isRaceApplicable());
        System.out.println(bird.getClass().getSimpleName() + ": " + bird.isRaceApplicable());

    }
}
