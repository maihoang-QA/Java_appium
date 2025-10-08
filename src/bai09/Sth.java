package bai09;

public interface Sth {

    void sayHello(String name);

    default void geeting(){
        System.out.println("ABC");
    }
}
