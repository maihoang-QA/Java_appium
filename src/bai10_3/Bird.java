package bai10_3;

public class Bird extends Animal{
    public Bird(){
        flyBehavior = new FlyWithWings();
    }

    public void disableFlyBehavior(){
        flyBehavior = new FlyNoWay(); //Biến behavior của con chim là ko bay dc nữa
    }
}
