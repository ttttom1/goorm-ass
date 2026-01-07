package org.example.goorm.arr0106;

public class Test04 {
    public static void main(String[] args) {
        System.out.println("두 주사위의 눈의 합이 6이 되는 경우:");

        for (int i = 1; i <= 6; i++) {       // 첫 번째 주사위
            for (int j = 1; j <= 6; j++) {   // 두 번째 주사위
                if (i + j == 6) {
                    System.out.println( i + "+" + j + "=6");
                }
            }
        }
    }
}
