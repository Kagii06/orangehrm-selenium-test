package utils;

import java.util.Random;

public class RandomUtils {

    private static final Random random = new Random();

    public static Integer getIntegerRandom() {
        return random.nextInt(1000);
    }

    public static String getRandomString(String[] arrays) {
        int randomIndex = random.nextInt(arrays.length);
        return arrays[randomIndex];
    }
}