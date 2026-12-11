package com.joysistvi.s12.discussion;

public class Casting {

    public static void main(String[] args) {
        casting();
    }

    static void casting() {
        // up casting
        int x = 10;

        double y = x;
        System.out.println(y);

        // down casting
        double num = 10.9;

        int num2 = (int) num;
        System.out.println(num2);
    }
}
