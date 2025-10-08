package lesson6_exercise;

import java.security.SecureRandom;

public class Horse extends Animal{
    public Horse() {
        super(new SecureRandom().nextInt(75));

    }


}
