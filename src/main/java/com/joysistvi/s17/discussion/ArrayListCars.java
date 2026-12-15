package com.joysistvi.s17.discussion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListCars {

    public static void main(String[] args) {
        // Instantiate an ArrayList
        List<String> cars = new ArrayList<>();
        cars.add("BMW");
        cars.add("Lightning Mcqueen");
        cars.add("Tesla");
        cars.add("Porsche");
        cars.add(1, "Ferrari");
        cars.set(4, "Isuzu");
        //System.out.println(cars.get(0));
//        for(int i = 0; i < cars.size(); i++) {
//            System.out.println(cars.get(i));
//        }

//        for(String car : cars) {
//            System.out.println(car);
//        }

        //Collections.sort(cars);

        //Collections.reverse(cars);

        Collections.shuffle(cars);
        cars.forEach(System.out::println);










//        cars.remove("Tesla");
//        cars.remove(0);
//
//        if(cars.removeAll(cars)) {
//            System.out.println("Remove Successful!");
//        }
//
//        cars.clear();


    }
}

// Create
// Update
// Read
// Delete