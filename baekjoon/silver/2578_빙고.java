/*
 * [백준 silver] 빙고
 * https://acmicpc.net/problem/2578
 */

import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");

        int[][] arr = new int[5][5];
        int[][] bingo = new int[12][5];
        boolean[][] visited = new boolean[12][5];
        int answer = 0;

        // 빙고 판 저장
        for(int i = 0; i < 5; i++){
            st = new StringTokenizer(br.readLine());

            for(int j = 0; j < 5; j++){
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        // 가로, 세로줄 빙고 저장
        for(int i = 0; i < 5; i++){
            for(int j = 0; j < 5; j++){
                bingo[i][j] = arr[i][j];
                bingo[i + 5][j] = arr[j][i];
            }
        }

        // 대각선 빙고 저장
        for(int i = 0; i < 5; i++){
            bingo[10][i] = arr[i][i];
            bingo[11][i] = arr[i][4 - i];
        }

        // 사회자가 부르는 숫자
        for(int i = 0; i < 5; i++){
            st = new StringTokenizer(br.readLine());

            for(int j = 0; j < 5; j++){
                int num = Integer.parseInt(st.nextToken());
                int count = 0;

                answer++;

                // 빙고판에 표시
                for(int k = 0; k < 12; k++){
                    for(int l = 0; l < 5; l++){
                        if(bingo[k][l] == num){
                            visited[k][l] = true;
                        }
                    }
                }

                // 빙고 검사
                for(int k = 0; k < 12; k++) {
                    boolean isBingo = true;

                    for (int l = 0; l < 5; l++) {
                        if (!visited[k][l]) {
                            isBingo = false;
                        }
                    }

                    // 만약 한 줄이 다 채워졌다면 count 증가
                    if (isBingo) {
                        count++;
                    }
                }

                // 3줄 이상 빙고면 사회자가 부른 숫자의 개수를 출력
                if(count >= 3){
                    System.out.println(answer);
                    return;
                }
            }
        }
    }
}