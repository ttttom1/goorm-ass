package org.example.simulation;

import java.util.Arrays;

class Sim1Answer {
    public char[] solution(int n, int[][] ladder){
        char[] answer = new char[n];
        for(int i = 0; i < n ;i++) {
            answer[i] = (char)(i + 'A');
        }//[A,B,C,]


        for(int[] line:ladder){
            for (int j : line) {
                swap(answer, j-1);
            }
        }

        return answer;
    }

    private void swap(char[] arr, int i) {
        char temp = arr[i];
        arr[i] = arr[i+1];
        arr[i+1] = temp;
    }



    public static void main(String[] args){
        Sim1Answer T = new Sim1Answer();
        System.out.println(Arrays.toString(T.solution(5, new int[][]{{1, 3}, {2, 4}, {1, 4}})));
        System.out.println(Arrays.toString(T.solution(7, new int[][]{{1, 3, 5}, {1, 3, 6}, {2, 4}})));
        System.out.println(Arrays.toString(T.solution(8, new int[][]{{1, 5}, {2, 4, 7}, {1, 5, 7}, {2, 5, 7}})));
        System.out.println(Arrays.toString(T.solution(12, new int[][]{{1, 5, 8, 10}, {2, 4, 7}, {1, 5, 7, 9, 11}, {2, 5, 7, 10}, {3, 6, 8, 11}})));
    }
}
