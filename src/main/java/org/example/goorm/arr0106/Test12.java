package org.example.goorm.arr0106;

import java.util.Scanner;

public class Test12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        while (true) {
            System.out.print("정수값：");
            n = sc.nextInt();
            if (n > 0) break;
        }

        int count = 0;
        int temp = n;
        while (temp > 0) {
            temp /= 10;
            count++;
        }

        System.out.println("그 수는 " + count + "자리입니다.");

        sc.close();
    }
}
