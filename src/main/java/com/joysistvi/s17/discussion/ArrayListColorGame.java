package com.joysistvi.s17.discussion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListColorGame {

    public static void main(String[] args) {
        List<String> dice = new ArrayList<>();
        System.out.println("* Color Game *");

        dice.add("Yellow");
        dice.add("Blue");
        dice.add("Red");
        dice.add("Green");
        dice.add("White");
        dice.add("Pink");


        for (int i = 0; i < 3; i++) {
            Collections.shuffle(dice);
            System.out.println(dice.get(0));
        }




    }
}
