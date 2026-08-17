package Utilities;

public class DataGenerator {

    public static String generateUniqueEmail(String name) {

        return name.toLowerCase()
                + System.currentTimeMillis()
                + "@gmail.com";
    }

}