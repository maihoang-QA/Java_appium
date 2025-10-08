package bai06;

//Concrete class | Child Class
public class BatteyRobotCat extends RobotCat{
    private String batteryType;

    public BatteyRobotCat() {
    }

    //super: Đang gọi tới contructor của cha thì ở class TestRobotCat sẽ k pải dùng setter mà dùng trực tiếp
    //hàm contructor để khởi tạo gía trị name + productionDate cho BatteyRobotCat

    public BatteyRobotCat(String name, String productionDate, String batteryType) {
        super(name, productionDate);
        this.batteryType = batteryType;
    }

    public String getBatteryType() {
        return batteryType;
    }

    public void setBatteryType(String batteryType) {
        this.batteryType = batteryType;
    }

    public void runWithBattery(){
        System.out.println("runWithBattery");
    }

    //@: Annotation
    //.: dot notation
    //Overriding: Chỉ xuất hiện khi kế thừa

    @Override
    public void charge() {
        //Gọi lại hàm của cha
        //Thêm hàm của mình
        super.charge();
        System.out.print("With Battery Circuit");
    }
    //Chỉ có thể Override biến static, ko Override được method static
}
