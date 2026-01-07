package org.example.goorm.ass0105;

import java.util.Scanner;

public class Test09 {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);

        System.out.println("정수 입력하세요");
        int fir = scanner.nextInt();
        System.out.println("정수 입력하세요.");
        int sec = scanner.nextInt();
        int max = ((fir-sec)< 0)? sec: fir;
        System.out.println("정수 " + fir + " 과 정수 " + 50 + " 중에서 최대값:"+ max);
    }
}
