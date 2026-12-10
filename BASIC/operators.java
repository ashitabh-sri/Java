package JAVA.NOTES;

public class operators {
    public static void main(String[] args){
        // Arithmetic Operators
        int a = 5 + 3; // Addition
        int b = 9 - 2; // Subtraction
        int c = 3 * 5; // Multiplication
        float d = 10 / 3; // Integer Division = 3
        float e = 10.0f / 3.0f; // Floating Point Division = 3.333...
        int f = 10 % 3; // Modulo (Remainder)
        System.out.println(a + " " + b + " " + c +  " " + d + " " + e + " " + f);

        // Compound Operators
        a += 5; // a = a + 5
        a -= 3;
        a *= 4;
        a /= 6;
        a %= 2;
        System.out.println(a);

        // Increment & Decrement Operators
        ++a; // Pre
        System.out.println(a);
        --a;
        System.out.println(a);
        a++; // Post
        System.out.println(a);
        a--;
        System.out.println(a);

        // Bitwise Operators
        a = 5; // 0101
        b = 3; // 0011
        System.out.println((a & b) + " Binary: " + Integer.toBinaryString(a & b)); // AND : 1 -> both bits are 1, otherwise 0
        System.out.println((a | b) + " Binary: " + Integer.toBinaryString(a | b)); // OR : 0 -> both bits are 0, otherwise 1
        System.out.println((a ^ b) + " Binary: " + Integer.toBinaryString(a ^ b)); // XOR : 0 -> Same bits, 1 -> Different bits
        System.out.println(~a + " Binary: " + Integer.toBinaryString(~a)); // NOT : 0 -> 1, 1 -> 0
        System.out.println((a << 1) + " Binary: " + Integer.toBinaryString(a << 1)); // Left Shift : shifts bits to left
        System.out.println((a >> 1) + " Binary: " + Integer.toBinaryString(a >> 1)); // Right Shift : shifts bits to right

        // Relational Operators
        a = 10;
        b = 5;
        System.out.println(a < b); // Less than
        System.out.println(a > b); // Greater than
        System.out.println(a == b); // Equal to
        System.out.println(a != b); // Not Equal
        System.out.println(a <= b); // Less than or Equal to
        System.out.println(a >= b); // Greater than or Equal to

        // Logical Operators
        System.out.println(a < b && a != b); // Logical AND
        System.out.println(a == b || a > b); // Logical OR
        System.out.println(!(a < b)); // Logical NOT
    }
}