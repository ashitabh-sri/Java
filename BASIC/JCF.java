package JAVA.NOTES;

// importing JAVA utility packages for use
import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;

import java.util.Set;
import java.util.HashSet;
import java.util.LinkedHashSet;

import java.util.Map;
import java.util.HashMap;
import java.util.LinkedHashMap;

// Java Collections Framework : built-in framework for storing and manipulating groups of objects efficiently.
public class JCF {
    public static void main(String[] args) {
        // List : interface for ArrayList & LinkedList (polymorphism is working inside)
        List<Integer> arr = new ArrayList<Integer>(); // makes array of size 10
        arr.add(1); // adds elements in ArrayList
        arr.add(5);
        arr.add(8);
        arr.add(14);
        arr.add(17);
        arr.add(24);
        System.out.println(arr); // prints the array
        List<Integer> arr1 = new ArrayList<Integer>(); // if full, increases size by 1.5x
        arr1.add(2);
        arr1.add(6);
        arr1.add(9);
        arr1.add(15);
        arr1.add(18);
        arr1.addAll(arr); // add all elements of arr
        arr1.contains(24); // checks if given element present
        System.out.println(arr1);

        List<Integer> llist = new LinkedList<Integer>(); // makes a linked list with no predefined size
        llist.add(1); // stores a num &..
        llist.add(5); // ..pointer to next num
        llist.add(8);
        llist.add(14);
        llist.add(17);
        llist.add(24);
        System.out.println(llist); // prints the linked list

        // Set : HashSet & LinkedHashSet
        Set<Integer> set = new HashSet<Integer>(); // stores using Hash function on input values, only stores unique numbers
        set.add(1); // no insertion order
        set.add(1);
        set.add(5);
        set.add(2);
        set.add(9);
        set.contains(5); // faster search than List
        System.out.println(set);

        Set<Integer> set1 = new LinkedHashSet<Integer>(); // same but..
        set1.add(1); // ..preserves insertion order
        set1.add(1);
        set1.add(5);
        set1.add(2);
        set1.add(9);
        System.out.println(set1);

        // Map : HashMap & LinkedHashMap
        Map<Integer, String> map = new HashMap<Integer, String>(); // stores by using Hash function on keys
        map.put(21, "Aryan Kaushik"); // no order
        map.put(26, "Ashitabh Srivastava");
        map.put(27, "Ashutosh Yadav");
        System.out.println(map.get(26));

        Map<Integer, String> map1 = new LinkedHashMap<Integer, String>(); // stores by using Hash function on keys
        map1.put(21, "Aryan Kaushik"); // insertion order preserved
        map1.put(26, "Ashitabh Srivastava");
        map1.put(27, "Ashutosh Yadav");
        System.out.println(map1.get(26));
    }
}