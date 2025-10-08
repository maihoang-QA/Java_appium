package bai07;

public class Animal {
    private final int speed;
    private final boolean hasFly;

    public Animal(Builder builder){
        this.hasFly = builder.hasFly;
        this.speed = builder.speed;
    }

    public boolean isHasFly(){
        return hasFly;
    }

    public int getSpeed() {
        return speed;
    }

    //Inner Class
    public static class Builder{
        private int speed;
        private boolean hasFly;

        Builder(){

        }

        public Builder hasFly(boolean hasFly){
            this.hasFly = hasFly;
            return this;
        }

        public Builder speed(int speed){
            this.speed = speed;
            return this;
        }

        public Animal build(){
            return new Animal(this);
        }



    }



}
