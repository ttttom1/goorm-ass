package org.example.goorm.arr0106;

import java.util.Scanner;

public class Test10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        //till valid variable
        while (true) {
            System.out.print("n 값: ");
            n = sc.nextInt();

            if (n > 0) {
                break;
            }
        }
        //print result
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        System.out.println("1부터 " + n + " 까지의 총합: " + sum);

        sc.close();
    }
}