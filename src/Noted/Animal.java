package Noted;

public abstract class Animal {
    protected String name;
    protected int speed;
    protected boolean canFly;

    public Animal(String name, int speed, boolean canFly){
        this.name = name;
        this.speed = speed;
        this.canFly = canFly;
    }

    public abstract String makeSound();//phương thức trừu tượng

    public String getName(){
        return name;
    }
}
