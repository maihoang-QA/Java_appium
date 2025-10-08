package bai06;

public class TestRobotCat {
    public static void main(String[] args) {
        BatteyRobotCat batteyRobotCat = new BatteyRobotCat("batteyRobotCat","10/08/2021", "AAA - Con O");
        System.out.println(batteyRobotCat.getName());
        System.out.println(batteyRobotCat.getProductionDate());
        //Có 2 cách để xử lý khi thêm 1 thuộc tính ms vào Class con (nếu ko thêm thuộc tính đó vào
        //hàm contructor cũ (hàm contructor có super()_gọi đến contructor của Class Cha)
        // Dùng Setter của thuộc tính đó
        // Tạo 1 contructor có 3 đối số (2 đối số cũ + 1 đối số của thuôc tính mới)
        System.out.println(batteyRobotCat.getBatteryType());
        batteyRobotCat.runWithBattery();
        batteyRobotCat.charge();

        System.out.println("\n=========\n");


        SolarEnergyRobotCat solarEnergyRobotCat = new SolarEnergyRobotCat("solarEnergyRobotCat","10/08/2021");
        System.out.println(solarEnergyRobotCat.getName());
        System.out.println(solarEnergyRobotCat.getProductionDate());
        solarEnergyRobotCat.runSolarEnergy();
        solarEnergyRobotCat.charge();
        //Khi mà muốn dùng lại 1 cái j đó về attribute các kiểu bên trong của class cha
        //1- Dùng setter
        //2- Dùng super()_Gọi tới contructor của Cha

        //Overriding là kỹ thuật mà ở đó nó đi viết 1 cái hàm đã có bên Class cha rồi cùng kiểu trả về, cùng tên hay cùng parameter
        //Tức là giống y hệt hàm của Class cha, bên trong nội hàm mình sẽ thay đổi
        //Tức là đi viết lại phương thức sạc của cha theo cách sạc của mình


    }
}
