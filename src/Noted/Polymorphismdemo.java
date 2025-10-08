package Noted;

public class Polymorphismdemo {
    public static void main(String[] args) {
        Animal tiger = new Tiger();
        Animal eagle = new Eagle();

        System.out.println(tiger.getName() + " " +tiger.makeSound());
        System.out.println(eagle.getName() + " " +eagle.makeSound());
    }
    //Dù biến tiger và eagle đều có kiểu là Animal,
    //nhưng khi gọi makeSound(), Java sẽ tự động gọi phương thức của lớp con tương ứng → đây chính là đa hình.
}
