package bai06;

import java.security.SecureRandom;

public class TestRobotDg {
    public static void main(String[] args) {
        //NHững j liên quan tới static sẽ dc truy cập trực tiếp từ Class
        //Vì khi chạy chương trình n sẽ dc load lên trước cả những cái tương lai (instance của class)
        //static n sẽ chỉ tham chiếu ở những ô nhớ hiện tại, tham chiếu qua instance nó sẽ có giá trị null
        System.out.println(RobotDog.getDefaultName());

        RobotDog robotDog = new RobotDog("lulu");
        robotDog.getDefaultName();

        int randomSpeed = new SecureRandom().nextInt(50);
        System.out.println(randomSpeed);

        System.out.println(">>>>>>");
        SolarEnergyRobotCat solarEnergyRobotCat = new SolarEnergyRobotCat();
        System.out.println(solarEnergyRobotCat.getClass().getSimpleName());
    }
}
