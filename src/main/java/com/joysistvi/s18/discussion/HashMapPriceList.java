package com.joysistvi.s18.discussion;

import java.util.HashMap;
import java.util.Map;

public class HashMapPriceList {

    public static void main(String[] args) {
        Map<String, Double> priceList = new HashMap<>();
        priceList.put("Coffee", 120.00);
        priceList.put("Sandwich", 85.50);
        priceList.put("Bottle Water", 25.00);

        /*System.out.println(priceList.get("Bottle Water"));

        System.out.println(priceList.containsKey("Coffee"));
        System.out.println(priceList.containsValue(120.00));*/

        // Using keySet() when you only need Keys
        for (String item : priceList.keySet()) {
            System.out.println("Product: " + item);
        }

        // Using values() when you only need values
        for (Double item : priceList.values()) {
            System.out.println("Product: " + item);
        }

        // Traversing a map using forEach() with a Lamda Expression
        priceList.forEach((item, price) -> System.out.println(item + " : " + price));
    }
}
