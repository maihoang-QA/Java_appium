package bai10_1;

public abstract class Animal {

    IFlyBehavior flyBehavior;

    protected  boolean isRaceApplicable(){
        return flyBehavior.flyAble();
    }
}
