package bai05;

public class TestRobotCat {
    public static void main(String[] args) {
        RoBotCat roBotCat = new RoBotCat();
        RoBotCat mimi = new RoBotCat("mimi");
        System.out.println(mimi.getName());
        mimi.setName("Doraemon");
        System.out.println(mimi.getName());
        mimi.run();
        mimi.runWithSteps(3);

        //Khi in ra đối tượng của Class sẽ tự động gọi đến hàm toString
        System.out.println(mimi);


    }
}
