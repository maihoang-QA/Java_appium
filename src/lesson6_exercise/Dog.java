package lesson6_exercise;

import java.security.SecureRandom;

public class Dog extends Animal{
    //Class cha có default Contructor thì class con để contructor
    //public Dog() {} sẽ ko bị báo lỗi
    //Class cho chưa có default Contructor thì clas con để contructor
    //  public Dog() {} sẽ bị báo lỗi
    //Mún fix lỗi thì vào Class Cha để thêm 1 contructor ko có đối số vào


    public Dog(){
        super(new SecureRandom().nextInt(60));
    }

}
