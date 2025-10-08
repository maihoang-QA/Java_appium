package lesson6_exercise;

import java.security.SecureRandom;

public class Tiger extends Animal{
    public Tiger() {
        super(new SecureRandom().nextInt(100));
    }
}
