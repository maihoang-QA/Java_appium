package Noted;

public class Eagle extends Animal{
    public Eagle(){
        super("Eagle", 100, true);
    }

    @Override
    public String makeSound() {
        return "ooooooo";
    }
}
