package bai10_3;

public abstract class Animal {

    IFlyBehavior flyBehavior;

    protected boolean isRaceApplicable(){
        return flyBehavior.flyAble();  //trả về bay đc hay không bay dc
    }


}
