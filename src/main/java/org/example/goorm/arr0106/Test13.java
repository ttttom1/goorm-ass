package org.example.goorm.arr0106;
import java.util.Scanner;

public class Test13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        System.out.println("2자리의 정수를 입력하세요.");

        while (true) {
            System.out.print("입력：");
            n = sc.nextInt();

            if (n >= 10 && n <= 99) {
                break;
            }
        }

        System.out.println("입력값은 " + n);

        sc.close();
    }
}