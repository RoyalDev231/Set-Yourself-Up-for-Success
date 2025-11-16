package org.example;



import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

public class ListUtils {
    

    public static <T> ArrayList<T> removeDuplicates(ArrayList<T> list) {

        // Use a LinkedHashSet so we KEEP the original ordering
        Set<T> set = new LinkedHashSet<>(list);

        // Convert the set back into an ArrayList
        return new ArrayList<>(set);
    }
}