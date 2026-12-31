/*
 * [백준 silver] 체스판 다시 칠하기
 * https://acmicpc.net/problem/1018
 */

import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int answer = 2100000000;

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        // 체스판
        char[][] map = new char[n][m];

        // 체스판 입력받기
        for(int i = 0; i < n; i++){
            String oneLine = br.readLine();
            for(int j = 0; j < m; j++){
                map[i][j] = oneLine.charAt(j);
            }
        }

        // 체스판 한 칸씩 확인
        for(int i = 0; i < n - 7; i++){
            for(int j = 0; j < m - 7; j++){
                int temp = 0;

                // 시작칸 = 그대로 8 * 8에 바꿔야 할 칸 수 보기
                for(int k = 0; k < 8; k++){
                    for(int l = 0; l < 8; l++){
                        if(k % 2 == 0 && l % 2 == 0){
                            if(map[i][j] != map[i + k][j + l]){
                                temp++;
                            }
                        }
                        else if(k % 2 == 0 && l % 2 != 0){
                            if(map[i][j] == map[i + k][j + l]){
                                temp++;
                            }
                        }
                        else if(k % 2 != 0 && l % 2 != 0){
                            if(map[i][j] != map[i + k][j + l]){
                                temp++;
                            }
                        }
                        else{
                            if(map[i][j] == map[i + k][j + l]){
                                temp++;
                            }
                        }
                    }
                }

                answer = Math.min(answer, temp);

                temp = 0;

                // 시작칸 = 반대로 8 * 8에 바꿔야 할 칸 수 보기
                for(int k = 0; k < 8; k++){
                    for(int l = 0; l < 8; l++){
                        if(k % 2 == 0 && l % 2 == 0){
                            if(map[i][j] == map[i + k][j + l]){
                                temp++;
                            }
                        }
                        else if(k % 2 == 0 && l % 2 != 0){
                            if(map[i][j] != map[i + k][j + l]){
                                temp++;
                            }
                        }
                        else if(k % 2 != 0 && l % 2 != 0){
                            if(map[i][j] == map[i + k][j + l]){
                                temp++;
                            }
                        }
                        else{
                            if(map[i][j] != map[i + k][j + l]){
                                temp++;
                            }
                        }
                    }
                }

                answer = Math.min(answer, temp);
            }
        }
        System.out.println(answer);
    }
}
