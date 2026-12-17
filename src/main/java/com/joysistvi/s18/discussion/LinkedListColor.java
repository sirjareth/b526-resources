package com.joysistvi.s18.discussion;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class LinkedListColor {

    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>();

        colors.add("Yellow");
        colors.add("Blue");
        colors.add("Red");
        colors.add("Green");
        colors.add("White");
        colors.add("Pink");

        // Additional Methods for LinkedList
        colors.addFirst("Black");
        colors.addLast("Violet");
        colors.removeLast();
        colors.removeFirst();
        String firstColor = colors.getFirst();
        String lastColor = colors.getLast();

        colors.forEach((color) -> System.out.println(color));

//        System.out.println(firstColor);
//        System.out.println(lastColor);

        //colors.contains();
        // [] [] [] [] []

        /*
            Use an ArrayList when you need frequent reading/searching by position and rarely modify the middle of the list
            Use a LinkedList when you need frequent additions/deletions
         */
    }
}
