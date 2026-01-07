package org.example.goorm.ass0105;

import java.util.Scanner;

public class Test08 {
    public static void main(String[] args) {
        Scanner sc1 = new Scanner(System.in);

        System.out.println("정수 입력하세요.");
        int first = sc1.nextInt();


        System.out.println("정수 입력하세요.");
        int second = sc1.nextInt();

        System.out.println("정수 " + first + " 과 정수 " + second + " 의 합계:" + (first+second));
    }
}
