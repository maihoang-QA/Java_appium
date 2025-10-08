package bai06;

public class BatteryRobotDog extends RobotDog{

    //Static block: Dùng để override lại biến static của Class cha
    static {
        defaultName = "BatteryRobotDog";

    }



    public BatteryRobotDog() {
    }

    public BatteryRobotDog(String name) {
        super(name);
    }
}
