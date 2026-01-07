package org.example.goorm.ass0105;

import java.util.Scanner;

public class Test07 {
    public static void main(String[] args) {
        Scanner sc1 = new Scanner(System.in);

        System.out.println("이름을 입려하세요.");
        String name = sc1.nextLine();

        System.out.println("나이을 입려하세요.");
        int age = sc1.nextInt();


        System.out.println("이름은 " + name + ", 나이는 " + age + " 입니다");

    }
}
