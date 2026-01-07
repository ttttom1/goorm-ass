package org.example;

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // 입출력 예 #1
        int[] players1 = {0,2,3,3,1,2,0,0,0,0,4,2,0,6,0,4,2,13,3,5,10,0,1,5};
        System.out.println("예시1: " + sol.solution(players1, 3, 5));  // 기대: 7

        // 반례 1: 정수 나눗셈 버그
        int[] players2 = {0,5,0};
        System.out.println("반례1 (5/3): " + sol.solution(players2, 3, 2));  // 기대: 2, 실제: 1

        // 반례 2: 연속 피크
        int[] players3 = {0,6,0,6,0};
        System.out.println("반례2 (연속): " + sol.solution(players3, 3, 2));  // 기대: 2, 실제: 4

        // 반례 3: k=1 연속 동일
        int[] players4 = {3,3};
        System.out.println("반례3 (연속3): " + sol.solution(players4, 3, 1));  // 기대: 1, 실제: 2
    }
}