/*
 * [백준 silver] 달팽이
 * https://acmicpc.net/problem/1913
 */

import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 표의 크기
        int n = Integer.parseInt(br.readLine());

        // 찾고자 하는 수
        int m = Integer.parseInt(br.readLine());

        int[][] arr = new int[n][n];

        // 달팽이의 전진 방향
        int[] dx = new int[] {1, 0, -1, 0};
        int[] dy = new int[] {0, 1, 0, -1};

        // 현재 위치
        int nowX = 0;
        int nowY = 0;
        int dir = 0;

        int[] answer = new int[2];

        // 숫자 채우기
        for(int i = n * n; i >= 1; i--){

            if(i == m){
                answer[0] = nowX + 1;
                answer[1] = nowY + 1;
            }

            arr[nowX][nowY] = i;

            // x, y값이 0 ~ n - 1사이 + arr[x, y] == 0 이어야 한다
            if((nowX + dx[dir] < 0) || (nowX + dx[dir] >= n) || (nowY + dy[dir] < 0) || (nowY + dy[dir] >= n) || arr[nowX + dx[dir]][nowY + dy[dir]] != 0){
                dir += 1;
                dir %= 4;
            }

            // 다음 칸으로 전진
            nowX += dx[dir];
            nowY += dy[dir];
        }

        // 정답 출력
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println("");
        }

        System.out.println(answer[0] + " " + answer[1]);
    }
}