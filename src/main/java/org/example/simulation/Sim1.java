package org.example.simulation;

import java.util.*;
class Sim1 {
    public char[] solution(int n, int[][] ladder){
        char[] answer = new char[n];
        int temp = ladder.length;
        int[][] ladderInfo = new int[temp][n];

        for(int i = 0; i < ladder.length ; i++) {
            for(int j = 0; j < ladder[i].length ; j++) {
                int value = ladder[i][j];

                ladderInfo[i][value - 1] = 1;       //사다리 길 오른쪽으로 뻗었다? => 1
                ladderInfo[i][value] = -1;  //        왼쪽? => -1
            }
            System.out.println("");
        }

        //사다리 출력
        for(int i = 0; i < temp ; i++) {
            for( int j = 0 ; j < n ; j++) {
                System.out.print(ladderInfo[i][j] + " ");
            }
            System.out.println("");
        }

        //이제 하나씩 행 증가하면서 판단
        answer = ladderRes(n, ladderInfo, temp);

        return answer;
    }

    private char[] ladderRes(int n , int[][] ladderInfo,int ladderRow) {
        char[] res = new char[n];
        for(int j = 0; j < n ; j++) {
            //0,j로 시작
            int p = j;
            for (int i = 0; i < ladderRow; i++) {
                if(ladderInfo[i][p] == 1){
                    p++;
                }else if(ladderInfo[i][p] == -1) {
                    p--;
                }

            }
            res[p] = (char)('A' + j);

        }
        return res;
    }


    public static void main(String[] args){
        Sim1 T = new Sim1();
        System.out.println(Arrays.toString(T.solution(5, new int[][]{{1, 3}, {2, 4}, {1, 4}})));
        System.out.println(Arrays.toString(T.solution(7, new int[][]{{1, 3, 5}, {1, 3, 6}, {2, 4}})));
        System.out.println(Arrays.toString(T.solution(8, new int[][]{{1, 5}, {2, 4, 7}, {1, 5, 7}, {2, 5, 7}})));
        System.out.println(Arrays.toString(T.solution(12, new int[][]{{1, 5, 8, 10}, {2, 4, 7}, {1, 5, 7, 9, 11}, {2, 5, 7, 10}, {3, 6, 8, 11}})));
    }
}