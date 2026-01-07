package org.example.goorm.arr0106;

import java.util.Scanner;

public class Test07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("한 자리 정수값을 입력하시오");
        int input = sc.nextInt(); // input

        int totalSum = 0;
        StringBuilder process = new StringBuilder();

        for(int i = 1; i<= 100; i++){
            if(i%input ==0){
                if(process.length() == 0){
                    process.append(i);
                }else{
                    process.append("+").append(i);
                }
                totalSum +=i;
            }
        }

        System.out.println(process.toString() + " = " + totalSum);

        sc.close();
    }
}
