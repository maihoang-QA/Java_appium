package bai07;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class BuildAnimalTest {

    public static void main(String[] args) {
        Animal Horse = new Animal.Builder().hasFly(false).speed(50).build();
        Animal Tiger = new Animal.Builder().hasFly(false).speed(60).build();
        Animal Goose = new Animal.Builder().hasFly(false).speed(70).build();
        Animal Eagle = new Animal.Builder().hasFly(true).speed(80).build();
        Animal Crow = new Animal.Builder().hasFly(true).speed(90).build();

        //Danh sách các động vật
        List<Animal> animals = Arrays.asList(Horse,Tiger,Goose,Eagle,Crow);
        //Phân loại động vật
        List<Animal> animalsThatCanFly = animals.stream()
                .filter(Animal::isHasFly)
                .collect(Collectors.toList());

        List<Animal> animalsThatCannotFly = animals.stream()
                .filter(animal -> !animal.isHasFly())
                .collect(Collectors.toList());

        //Tìm ra con vật có tốc độ cao nhất trong danh sách bay được
        Animal winner = animalsThatCanFly.stream()
                .max(Comparator.comparingInt(Animal::getSpeed))
                .orElseThrow(() -> new IllegalStateException("Không có con vật nào bay được"));

        // In ra các danh sách và người chiến thắng
        System.out.println("Danh sách các con vật bay được:");
        animalsThatCanFly.forEach(animal -> System.out.println(animal.getClass().getSimpleName() + " with speed " + animal.getSpeed()));

        System.out.println("\nDanh sách các con vật không bay được:");
        animalsThatCannotFly.forEach(animal -> System.out.println(animal.getClass().getSimpleName() + " with speed " + animal.getSpeed()));

        System.out.println("\nWinner: " + winner.getClass().getSimpleName() + " with speed " + winner.getSpeed());





    }
}
