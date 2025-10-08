package bai05;

public class RoBotCat {
    //Tất cả những j liên quan đến đặc tính của class thì để private
    private String name;

    //By default 1 Class sẽ sinh ra cho mình 1 Contructor ko có đối số
    //Chạy hàm main trong class TestRoBotCat ->ở thư mục output sẽ thấy bài 05
    //-> Kích vào class RobotCat trong đó -> sẽ thấy được hàm contructor măc định của class
    //-> Là hàm contructor ko có đối số -> Sẽ chỉ thấy khi run (compile )
    //Còn bình thường best practive là sẽ dựng 1 hàm không có + có đối số trong class
    public RoBotCat(){};

    public RoBotCat(String name){
        this.name = name;
        //this.name tham chiêú tới  private String name
        //tên của con mèo đc sản xuất (private String name) phải bằng cái tên tôi nói cho ông (String name)
    }

    //Getters
    public String getName(){
        return this.name;
    }

    //Setters
    public void setName(String name){
        this.name=name;
    }

    public void run(){
        System.out.println("Running....");
    }

    public void runWithSteps(int steps){
        for (int initStep =0; initStep < steps; initStep++){
            System.out.println("Running at step: " + (initStep+1));
        }
    }

    @Override
    public String toString() {
        return "RoBotCat{" +
                "name='" + name + '\'' +
                '}';
    }
}
