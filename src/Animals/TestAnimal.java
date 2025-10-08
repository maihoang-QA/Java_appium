package Animals;

import java.util.Arrays;
import java.util.List;

public class TestAnimal {
    public static void main(String[] args) {
        Horse horse = new Horse();
        Tiger tiger = new Tiger();
        Dog dog = new Dog();

        int horseSpeed = horse.getSpeed();
        int tigerSpeed = tiger.getSpeed();
        int dogSpeed = dog.getSpeed();

        // In ra tốc độ của từng loài động vật
        System.out.println("Horse speed: " + horseSpeed + " km/h");
        System.out.println("Tiger speed: " + tigerSpeed + " km/h");
        System.out.println("Dog speed: " + dogSpeed + " km/h");

        // So sánh tốc độ và tìm người chiến thắng
        int maxSpeed = Math.max(horseSpeed, Math.max(tigerSpeed, dogSpeed));

        // Xác định người chiến thắng
        if (maxSpeed == horseSpeed) {
            System.out.println("Winner is " + horse.getClass().getSimpleName() + ", with speed: " + horseSpeed + " km/h");
        } else if (maxSpeed == tigerSpeed) {
            System.out.println("Winner is " + tiger.getClass().getSimpleName() + ", with speed: " + tigerSpeed + " km/h");
        } else {
            System.out.println("Winner is " + dog.getClass().getSimpleName() + ", with speed: " + dogSpeed + " km/h");
        }
    }
    }

