package lesson6_exercise;

import java.util.Arrays;
import java.util.List;

public class RacingController {

    //Controller
    public static Animal getMaxSpeedAnimal(List<Animal> animals){
        Animal winner = null;
        for (Animal currentAnimal : animals) {
            if (winner==null)
                winner = currentAnimal;
            else {
                if (winner.getSpeed() < currentAnimal.getSpeed()){
                    winner = currentAnimal;
                }
            }
        }

        return winner;
    }

    public static void main(String[] args) {
        //Khởi tạo 1 đối tượng của lớp Animal sẽ bằng 1 đối tượng mới của các lớp con

        Animal tiger = new Tiger();
        Animal horse = new Horse();
        Animal dog = new Dog();

        Animal winner =  RacingController.getMaxSpeedAnimal(Arrays.asList(tiger, horse, dog));

        System.out.println("Winner is: " + winner.getClass().getSimpleName());
        System.out.println("Winner's speed was: " + winner.getClass().getSimpleName());



    }
}
