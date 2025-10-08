package bai06;

public class SolarEnergyRobotCat extends RobotCat{
    public SolarEnergyRobotCat() {
    }

    //Dùng super để gọi tới contructor của cha thì ở class TestRobotCat sẽ k pải dùng setter mà dùng trực tiếp
    //hàm contructor để khởi tạo gía trị name + productionDate cho BatteyRobotCat
    public SolarEnergyRobotCat(String name, String productionDate) {
        super(name, productionDate);
    }

    public void runSolarEnergy(){
        System.out.println("runSolarEnergy");
    }

    @Override
    public void charge() {
        //Gọi lại hàm của cha
        //Thêm hàm của mình

        super.charge();
        System.out.print("With SolarEnergy Circuit");
    }
}
