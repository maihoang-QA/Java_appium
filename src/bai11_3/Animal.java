package bai11_3;

public class Animal {
    protected int speed;
    protected static int totalSpeed = 0;
    protected static int count =0;

    public Animal(int speed){
        this.speed = speed;

        //Cộng dồn khi mỗi con vật dc khởi tạo
        totalSpeed += speed;
        count++;
    }

    public static double getAverageSpeed(){
        if (count==0)
            return 0;
        return totalSpeed/count;
    }

}
