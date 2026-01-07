package org.example.goorm.ass0105;

public class Test03 {
    public static void main(String[] args) {
        char ch = 'Z';
        boolean b = (ch - 'a' <= 25 && ch - 'a' >= 0 ) || (ch - 'A'<= 25 && ch - 'A'>=0);
        System.out.println(b);

    }
}
