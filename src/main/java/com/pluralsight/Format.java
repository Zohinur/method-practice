package com.pluralsight;

public class Format {
    public static void main(String[] args) {
        String firstName = "Zohinur";
        String lastName = "Miah";
        String name = formatName(firstName, lastName);
        System.out.println(name);
    }

    public static String formatName(String first, String last) {
        return last + "," + first;
    }
}
