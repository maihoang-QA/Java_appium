package bai07;

public class Cat {

    private  String name;

    public Cat(String name) {
        this.name = name;
    }

    //Service Method
    public void setName(String name){
        this.name = name;
    }

    //Support Method
    private String adjustName(String name){
        return "Cat: " + name;
    }
}
