package bai07;

import javafx.util.Builder;

//Builder Design Pattern
//Tất cả attribute đều là private final
//Contructor phải là private
public class House {

    private final boolean hasOngKhoi;
    private final String color;

    private House(Builder builder){
        this.hasOngKhoi = builder.hasOngKhoi;
        this.color = builder.color;
    }

    public void buildHouse(){
        System.out.println("Build the house with ong Khoi: " +this.hasOngKhoi);
        if (this.color==null){
            System.out.println("Build the house with color: Blue");
        }else {
            System.out.println("Build the house with color: " + this.color);
        }
    }

    //Inner Class _ 1 class nằm trong 1 class
    public static class Builder{
        private boolean hasOngKhoi;
        private String color;

        Builder(){

        }
        public Builder hasOngKhoi(boolean hasOngKhoi){
            this.hasOngKhoi = hasOngKhoi;
            return this;
        }

        public Builder color(String color){
            this.color = color;
            return this;
        }

        //this sẽ chứa thông tin các thuộc tính của Builder là hasOngKhoi và color
        //Sau đó, this sẽ được truyền vào constructor của lớp House
        public House build(){
            return new House(this);
        }


    }




}
