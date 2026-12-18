package com.pluralsight;

import com.pluralsight.collection.FixedList;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        FixedList<Integer> numbers = new FixedList<>(3);
        numbers.add(10);
        numbers.add(3);
        numbers.add(92);

        try {
            numbers.add(43);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Numbers size: " + numbers.getItems().size());

        FixedList<LocalDate> dates = new FixedList<>(2);
        dates.add(LocalDate.now());
        dates.add(LocalDate.now());
        // dates.add(15); // Uncomment briefly to see the compile error.

        System.out.println("Dates size: " + dates.getItems().size());
    }
}