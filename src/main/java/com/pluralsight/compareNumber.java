package com.pluralsight;

public class compareNumber {
    public static void main(String[] args) {
        System.out.println(isEven(3));
        System.out.println(isPositive(2));
    }
    public static boolean isEven(int number) {
        return number % 2 ==0;
    }
    public static boolean isPositive(double w) {
        return w>0;
    }

}

