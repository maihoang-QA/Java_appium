package lesson6_exercise;

public class Animal {
    private int speed;

    public Animal(){
        
    }
    public Animal(int speed){
        this.speed=speed;
    }

    public int getSpeed(){
        return this.speed;
    }

    //Class Cha pải có 1 contructor default (Contructor ko có đối số)
    //Thì khi Class Con extend Class cha, nếu class con ko có contructor default thì mới ko bị lôĩ

    //Hoặc ở Class cha ko có contructor default,mà chỉ có 1 contructor có đối số
    // Thì ở Class con extend Class cha phải có 1 contructor default (contructor ko có đối số)


}
