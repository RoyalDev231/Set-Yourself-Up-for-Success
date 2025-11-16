package org.example;

import java.util.ArrayList;

public class App {

    public static void main(String[] args) {
        System.out.println("🧪 Testing removeDuplicates(...)");

        // Example 1: Empty list
        ArrayList<Integer> numsEmpty = new ArrayList<>();
        System.out.println("removeDuplicates([]) -> " + ListUtils.removeDuplicates(numsEmpty));

        // Example 2: No duplicates
        ArrayList<Integer> nums123 = new ArrayList<>();
        nums123.add(1);
        nums123.add(2);
        nums123.add(3);
        System.out.println("removeDuplicates([1, 2, 3]) -> " + ListUtils.removeDuplicates(nums123));

        // Example 3: String duplicates
        ArrayList<String> letters = new ArrayList<>();
        letters.add("A");
        letters.add("A");
        letters.add("B");
        System.out.println("removeDuplicates([\"A\", \"A\", \"B\"]) -> " + ListUtils.removeDuplicates(letters));

        // Example 4: Many duplicates
        ArrayList<Integer> numsDup = new ArrayList<>();
        numsDup.add(1);
        numsDup.add(1);
        numsDup.add(3);
        numsDup.add(3);
        numsDup.add(5);
        numsDup.add(5);
        System.out.println("removeDuplicates([1, 1, 3, 3, 5, 5]) -> " + ListUtils.removeDuplicates(numsDup));
    }
}
