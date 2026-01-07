package org.example.simulation;

class Sim3Answer {
    public int solution(int[][] board){
        int answer = 0;
        int n = 10;
        int count = 0;
        int[] dx = {-1, 0, 1, 0};
        int[] dy = { 0, 1, 0,-1};
        int mx = 0, my = 0;
        int tx = 0, ty = 0;
        int d1 = 0, d2 = 0;


        boolean flag1 = false,flag2 = false;
        for(int i = 0; i < n;i++) {  //man loc, target loc finding
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 2) {
                    mx = i;
                    my = j;
                    flag1 = true;
                } else if (board[i][j] == 3) {
                    tx = i;
                    ty = j;
                    flag2 = true;
                }
                if (flag1 && flag2) break;
            }
            if (flag1 && flag2) break;
        }

        //finding
        while(true){
            count++;

            if(count > 10000) return 0;

            int nmx = mx + dx[d1];
            int nmy = my + dy[d1];

            int ntx = tx + dx[d2];
            int nty = ty + dy[d2];
            System.out.println(nmx+", "+nmy);


            if((nmx < 0) ||(nmx >= n) || (nmy <0) || (nmy >= n) || board[nmx][nmy] == 1){
                d1 = (d1 + 1) % 4;
            } else {
                mx = mx + dx[d1];
                my = my + dy[d1];
            }

            if((ntx < 0) ||(ntx >= n) || (nty <0) || (nty >= n) || board[ntx][nty] == 1){
                d2 = (d2 + 1) % 4;
            } else {
                tx = tx + dx[d2];
                ty = ty + dy[d2];
            }
            if((mx == tx) && (my == ty)) {
                return count;
            }

        }
    }

    public static void main(String[] args){
        Sim3Answer T = new Sim3Answer();
        int[][] arr1 = {{0, 0, 0, 0, 0, 0, 1, 0, 0, 0},
                        {0, 0, 0, 0, 1, 0, 0, 0, 0, 0},
                        {0, 0, 0, 1, 0, 0, 0, 1, 0, 0},
                        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                        {0, 0, 0, 1, 0, 0, 0, 2, 0, 0},
                        {1, 0, 0, 0, 0, 0, 1, 0, 0, 0},
                        {0, 0, 0, 1, 0, 0, 0, 0, 0, 0},
                        {0, 0, 0, 0, 0, 3, 0, 0, 0, 1},
                        {0, 0, 0, 1, 0, 1, 0, 0, 0, 0},
                        {0, 1, 0, 1, 0, 0, 0, 0, 0, 0}};
        System.out.println(T.solution(arr1));
        int[][] arr2 = {{1, 0, 0, 0, 1, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 1, 0, 0, 0},
                {0, 0, 1, 1, 0, 0, 0, 1, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 1, 0, 1, 0, 0, 0, 0},
                {1, 0, 0, 0, 0, 0, 1, 0, 1, 0},
                {0, 0, 0, 1, 0, 0, 0, 0, 0, 0},
                {0, 0, 1, 0, 0, 0, 0, 0, 2, 1},
                {0, 0, 0, 1, 0, 1, 0, 0, 0, 1},
                {0, 1, 0, 1, 0, 0, 0, 0, 0, 3}};
        System.out.println(T.solution(arr2));
    }
}