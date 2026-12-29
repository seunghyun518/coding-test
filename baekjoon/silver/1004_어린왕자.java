/*
 * [백준 silver] 어린왕자
 * https://acmicpc.net/problem/1004
 */

import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");

        int t = Integer.parseInt(br.readLine());

        for(int i = 0; i < t; i++){
            int answer = 0;

            st = new StringTokenizer(br.readLine());

            // 출발지(x1, y1), 목적지(x2, y2)
            int x1 = Integer.parseInt(st.nextToken());
            int y1 = Integer.parseInt(st.nextToken());
            int x2 = Integer.parseInt(st.nextToken());
            int y2 = Integer.parseInt(st.nextToken());

            // 행성의 개수
            int n = Integer.parseInt(br.readLine());

            for(int j = 0; j < n; j++){
                boolean sIsIn = false;
                boolean eIsIn = false;

                // 행성의 위치 + 반지름
                st = new StringTokenizer(br.readLine());

                int cx = Integer.parseInt(st.nextToken());
                int cy = Integer.parseInt(st.nextToken());
                int r = Integer.parseInt(st.nextToken());

                // 출발점이 행성계의 경계 안에 있는지 검사
                int ds = (cx - x1) * (cx - x1) + (cy - y1) * (cy - y1);
                if(ds < r * r){
                    sIsIn = true;
                }

                // 도착점이 행성계의 경계 안에 있는지 검사
                int de = (cx - x2) * (cx - x2) + (cy - y2) * (cy - y2);
                if(de < r * r){
                    eIsIn = true;
                }

                // 시작점과 도착점의 상태가 다르다면(운행 중 무조건 행성계의 경계를 지남)
                // answer + 1
                if(sIsIn != eIsIn){
                    answer++;
                }
            }
            System.out.println(answer);
        }
    }
}
