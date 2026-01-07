package org.example.goorm.arr0106;

public class Test02 {
    public static void main(String[] args) {
        int sum = 0;

        for (int i = 1; i <= 20; i++) {
            // 2의 배수가 아니고 동시에 3의 배수도 아닌 경우
            if (i % 2 != 0 && i % 3 != 0) {
                sum += i;
            }
        }

        System.out.println("총합: " + sum);
    }
}
