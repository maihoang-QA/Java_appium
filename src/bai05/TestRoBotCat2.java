package bai05;

import java.util.ArrayList;
import java.util.List;

public class TestRoBotCat2 {
    public static void main(String[] args) {
        List<RoBotCat> roBotCatList = new ArrayList<>();
        RoBotCat mimi = new RoBotCat("mimi");

        roBotCatList.add(mimi);
        roBotCatList.add(mimi);
        roBotCatList.add(mimi);

        for (RoBotCat roBotCat : roBotCatList) {
            System.out.println("Robot Cat name: " + roBotCat.getName());
        }

        mimi.setName("MeoMeo");

        for (RoBotCat roBotCat : roBotCatList) {
            System.out.println("Robot Cat name: " +roBotCat.getName());
        }

        //Sinh ra 1 đối tượng  RoBotCat mimi = new RoBotCat("mimi"); (chỉ là 1 vùng nhớ)
        // Sau đó add đối tượng vào list có 3 phần tử (3 đối tượng cùng trỏ đến 1 vùng nhớ của đối tượng mimi)
        //Thì khi set lại name cho mimi thì sẽ set lại name cho cả 3 phần tử của list

        //Case tạo ra 3 đối tượng vs 3 vùng nhớ khác nhau sau đó add vào list
        List<RoBotCat> catList = new ArrayList<>();
        RoBotCat cat1 = new RoBotCat("mimi");
        RoBotCat cat2 = new RoBotCat("meomeo");
        RoBotCat cat3 = new RoBotCat("doraemon");

        roBotCatList.add(cat1);
        roBotCatList.add(cat2);
        roBotCatList.add(cat3);

        for (RoBotCat roBotCat : roBotCatList) {
            System.out.println("RoBot Cat name: " + roBotCat.getName());

        }

        roBotCatList.get(1).setName("Doraemon_11");

        for (RoBotCat roBotCat : roBotCatList) {
            System.out.println("Robot Cat name: " + roBotCat.getName());

        }
    }
}
