package org.example.simulation;


import java.util.*;
class Sim2Answer {
    public int[] solution(int[][] board, int k) {
        int[] answer = new int[2];
        int n = board.length;
        int[] dx = {0, 1, 0,-1};
        int[] dy = {1, 0,-1, 0};
        int count = 0;
        int d = 0;
        int x = 0, y = 0;

        while(count < k) {
            int nx = x + dx[d];
            int ny = y + dy[d];
            if ((nx >= n) || (ny >= n) || (nx < 0) || (ny < 0) || board[nx][ny] == 1) {
                d = (d + 1) % 4;
//                System.out.println("direction changed");
            }else {
                x = x + dx[d];
                y = y + dy[d];
            }
//            System.out.println(x+" : "+y);
            count++;
        }
        answer = new int[]{x,y};
        return answer;
    }

    public static void main(String[] args) {
        Sim2Answer T = new Sim2Answer();

        int[][] arr1 = {{0, 0, 0, 0, 0},
                {0, 1, 1, 0, 0},
                {0, 0, 0, 0, 0},
                {1, 0, 1, 0, 1},
                {0, 0, 0, 0, 0}};
        System.out.println(Arrays.toString(T.solution(arr1, 10)));
        int[][] arr2 = {{0, 0, 0, 1, 0, 1},
                {0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 1},
                {1, 1, 0, 0, 1, 0},
                {0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0}};
        System.out.println(Arrays.toString(T.solution(arr2, 20)));
        int[][] arr3 = {{0, 0, 1, 0, 0},
                {0, 1, 0, 0, 0},
                {0, 0, 0, 0, 0},
                {1, 0, 0, 0, 1},
                {0, 0, 0, 0, 0}};
        System.out.println(Arrays.toString(T.solution(arr3, 25)));


    }
}
