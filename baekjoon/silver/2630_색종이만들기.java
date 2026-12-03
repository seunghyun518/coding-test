/*
 * [백준 silver] 색종이 만들기
 * https://acmicpc.net/problem/2630
 */

import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");

        int n = Integer.parseInt(br.readLine());

        // 종이 색상
        int[][] arr = new int[n][n];

        // 정답(하얀 색종이 개수, 파란 색종이 개수)
        int[] answer = new int[2];

        // 종이 색상 입력받기
        for(int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());

            for(int j = 0; j < n; j++){
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        // 검사해야하는 종이들 모음
        Queue<int[]> q = new LinkedList<>();

        // 첫 종이 입장(시작 행 = 0, 시작 열 = 0, 길이 = n)
        q.offer(new int[] {0, 0, n});

        // 모든 종이를 검사하면 끝
        while(!q.isEmpty()){
            int[] now = q.poll();
            boolean isOneColor = true;

            // 통일될 색
            int start = arr[now[0]][now[1]];

            // 한 가지 색으로 이루어졌는지 확인
            for(int i = now[0]; i < now[0] + now[2]; i++){
                for(int j = now[1]; j < now[1] + now[2]; j++){

                    // 한 번이라도 색상이 다르다면
                    if(arr[i][j] != start){

                        // flag 조작
                        isOneColor = false;
                    }
                }
            }

            if(isOneColor){
                answer[start] += 1;
            }
            else{
                // 잘린 종이들도 검사 목록에 추가
                q.offer(new int[] {now[0], now[1], now[2] / 2});
                q.offer(new int[] {now[0] + now[2] / 2, now[1], now[2] / 2});
                q.offer(new int[] {now[0], now[1] + now[2] / 2, now[2] / 2});
                q.offer(new int[] {now[0] + now[2] / 2, now[1] + now[2] / 2, now[2] / 2});
            }
        }

        System.out.println(answer[0]);
        System.out.println(answer[1]);
    }
}