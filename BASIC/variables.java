package JAVA.NOTES;

// JVM stores in Stack & Heap

public class variables {
    public static void main(String[] args) {
        // Numbers - Primitive, stores in Stack
        byte a = 1;
        System.out.println(a + " Byte, Byte Range: " + Byte.MIN_VALUE + " -> " + Byte.MAX_VALUE); // 2 ^ 7 (2 ^ (Size*8) - 1)

        short b = 2;
        System.out.println(b + " Bytes, Short Range: " + Short.MIN_VALUE + " -> " + Short.MAX_VALUE); // 2 ^ 15

        int c = 4;
        System.out.println(c + " Bytes, Integer Range: " + Integer.MIN_VALUE + " -> " + Integer.MAX_VALUE); // 2 ^ 31

        long d = 8L;
        System.out.println(d + " Bytes, Long Range: " + Long.MIN_VALUE + " -> " + Long.MAX_VALUE); // 2 ^ 65

        // Decimals
        float e = 123.456789f; // 4 Bytes
        System.out.println(e + ", Float Range: " + Float.MIN_VALUE + " -> " + Float.MAX_VALUE);

        double f = 123.456789012345678; // 8 Bytes
        System.out.println(f + ", Double Range: " + Double.MIN_VALUE + " -> " + Double.MAX_VALUE);

        // Boolean
        boolean isRich = true; // 1 Bit
        System.out.println(isRich + ", Either true or false!");

        // Character
        char ALPHABET = 'A'; // 2 Bytes
        char alphabet = 'a';
        System.out.println(
                (int) ALPHABET + ", Char Range in character: " + Character.MIN_VALUE + " -> " + Character.MAX_VALUE);
        System.out.println((int) alphabet + ", Char Range in integer: " + (int) Character.MIN_VALUE + " -> "
                + (int) Character.MAX_VALUE);

        // Higher Data Type = Lower Data Type : OK
        // Lower Data Type = Higher Data Type : Narrowing Conversion
        float g = 53.34523f;
        long h = (long) g;
        System.out.println(g + " Narrowed to " + h);

        // int a = 1; // primitive data type keyword
        // Integer b = 2; // same work but class with utilites

        // String
        String str1 = "Konichiwa"; // stores in Heap (string pool)
        String str2 = "Konichiwa";
        String str3 = new String("Konichiwa"); // makes new object in Heap
        System.out.println(str1 == str2); // true : same reference in pool
        System.out.println(str1 == str3); // false : different objects
        System.out.println(str1.equals(str3)); // true : same content

        // Strings are Immutable
        String txt = "ashitabh";
        String name = txt.toUpperCase(); // Operations give new string
        System.out.println(txt + " " + name); // doesn't change Orignal string
        name = name.toLowerCase(); // reassigning of string
        System.out.println(name);

        // String Operations
        System.out.println(name.length()); // no. of characters
        System.out.println(name.charAt(3)); // 0-based index
        System.out.println(name.substring(0, 4)); // inclusive, exclusive
        System.out.println(name.contains("tabh")); // if exists in string
        String fullname = name.replace("bh", "bh srivastava"); // not changing orignal string
        System.out.println(fullname);
    }
}