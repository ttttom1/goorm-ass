package org.example.goorm.arr0106;

public class Test06 {
    public static void main(String[] args) {
        // 주사위 3개
        for (int i = 1; i <= 6; i++) {
            for (int j = 1; j <= 6; j++) {
                for (int k = 1; k <= 6; k++) {
                    int product = i * j * k;
                    if (product % 3 == 0) {
                        System.out.println(i + " * " + j + " * " + k + " = " + product);
                    }
                }
            }
        }
    }
}