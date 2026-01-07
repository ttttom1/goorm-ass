package org.example.simulation;


import java.util.*;
class Sim2 {
    public int[] solution(int[][] board, int k) {
        int[] answer = new int[2];
        int time = 0;
        int i = 1;
        int j = 1;

        //one padding
        int[][] paddedBoard = new int[board.length + 2][board.length + 2];
        int outlineTop = 0;
        int outlineBottom = board.length + 1;
        for (int p = 0; p < paddedBoard.length; p++) {
            paddedBoard[outlineTop][p] = 1;
            paddedBoard[outlineBottom][p] = 1;
        }
        for (int p = 0; p < paddedBoard.length; p++) {
            paddedBoard[p][outlineTop] = 1;
            paddedBoard[p][outlineBottom] = 1;
        }
        for (int p = 1; p < paddedBoard.length - 1; p++) {
            for (int q = 1; q < paddedBoard.length - 1; q++) {
                paddedBoard[p][q] = board[p - 1][q - 1];
            }
        }

//
//        for (int p = 0; p < paddedBoard.length; p++) {
//            for (int q = 0; q < paddedBoard.length; q++) {
//                System.out.print(paddedBoard[p][q] + ", ");
//            }
//            System.out.println();
//        }

        int option = 1;
        while (time < k) {

            if (option == 1) {
                if(paddedBoard[i][j + 1] == 0) {
                    j++;
                    time++;
                } else {
                    option = 2;
                    time++;
                }
            } else if (option == 2) {
                if (paddedBoard[i + 1][j] == 0) {
                    i++;
                    time++;
                } else {
                    time++;
                    option = 3;
                }
            }else if(option == 3) {
                if (paddedBoard[i][j-1] == 0) {
                    j--;
                    time++;
                } else {
                    time++;
                    option = 4;
                }
            }else if(option == 4) {
                if (paddedBoard[i - 1][j] == 0) {
                    i--;
                    time++;
                } else {
                    time++;
                    option = 1;
                }
            }
        }
        answer[0] = i-1;
        answer[1] = j-1;

        return answer;
    }

    public static void main(String[] args) {
        Sim2 T = new Sim2();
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
