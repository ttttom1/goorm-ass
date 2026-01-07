package org.example;
class Solution {
    public int solution(int[] players, int m, int k) {
        //check
        int[][] table = new int[24+k][3];
        for(int i = 0; i < 24;i++) {
            table[i][0] = players[i];
            if(table[i][0] / m > table[i][1]){
                int addServer = (table[i][0] / m) - table[i][1];

                for(int j = 0; j < k;j++)
                {
                    table[i+j][1] += addServer;
                }
            }
        }


        for(int i = 0; i < 24; i ++) {

            int prev = (i == 0)? 0 : table[i-1][1];
            if(table[i][1] - prev > 0)
                table[i][2] = table[i][1] - prev;

        }
          for(int i = 0 ; i < 24 ; i++){
             for(int j =0;j<3;j++){
              System.out.print(table[i][j]);
             }
              System.out.println("");
          }


        //sum
        int sum = 0;
        for(int i = 0 ; i < 24; i++){
            sum += table[i][2];
        }
        int answer = sum;
        return answer;
    }
}