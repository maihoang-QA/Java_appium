package bai10_1;

public class Bird extends Animal{

    public Bird(){
        flyBehavior = new FlyWithWings();
    }

    //có thể set lại behavior của đối tượng
    public void disableBehavior(){
        flyBehavior = new FlyNoWay();
    }
}
