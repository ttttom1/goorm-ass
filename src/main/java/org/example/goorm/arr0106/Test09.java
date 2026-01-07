package org.example.goorm.arr0106;
import java.util.Scanner;

public class Test09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("세 정수의 최대값과 최소값을 구합니다.");
        System.out.print("a 값: ");
        int a = sc.nextInt();
        System.out.print("b 값: ");
        int b = sc.nextInt();
        System.out.print("a 값: ");
        int c = sc.nextInt();

        // 1. 최대값(max) 초기화
        int max = a;
        if (b > max) max = b;
        if (c > max) max = c;

        // 2. 최소값(min) 초기화
        int min = a;
        if (b < min) min = b;
        if (c < min) min = c;

        // 결과 출력
        System.out.println("최대값은 " + max + "입니다.");
        System.out.println("최소값은 " + min + "입니다.");

        sc.close();
    }
}
