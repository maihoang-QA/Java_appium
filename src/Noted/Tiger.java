package Noted;

public class Tiger extends Animal{
    public Tiger(){
        super("Tiger", 80, false);
    }

    @Override
    public String makeSound() {
        return "gruuuu";
    }
}
