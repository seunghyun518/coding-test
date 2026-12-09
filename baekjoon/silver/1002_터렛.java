/*
 * [백준 silver] 터렛
 * https://acmicpc.net/problem/1002
 */

import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");

        int t = Integer.parseInt(br.readLine());

        for(int i = 0; i < t; i++){

            // 입력받기
            st = new StringTokenizer(br.readLine());

            int x1 = Integer.parseInt(st.nextToken());
            int y1 = Integer.parseInt(st.nextToken());
            int r1 = Integer.parseInt(st.nextToken());

            int x2 = Integer.parseInt(st.nextToken());
            int y2 = Integer.parseInt(st.nextToken());
            int r2 = Integer.parseInt(st.nextToken());

            // 만약 위치가 같고, 거리도 같다면 위치의 개수가 무한대
            if(x1 == x2 && y1 == y2 && r1 == r2){
                System.out.println("-1");
                continue;
            }

            // 두 사람간의 거리 구하기
            int x = x1 - x2;
            int y = y1 - y2;

            int r = x * x + y * y;

            // 두 번째 사람이 다른 사람의 원 안에 있을 때
            if(r < r1 * r1 && r1 > r2){
                if(r == (r1 - r2) * (r1 - r2)){
                    System.out.println("1");
                }
                else if(r < (r1 - r2) * (r1 - r2)){
                    System.out.println("0");
                }
                else{
                    System.out.println("2");
                }
            }

            // 첫 번째 사람이 다른 사람의 원 안에 있을 때
            else if(r < r2 * r2 && r2 > r1){
                if(r == (r2 - r1) * (r2 - r1)){
                    System.out.println("1");
                }
                else if(r < (r2 - r1) * (r2 - r1)){
                    System.out.println("0");
                }
                else{
                    System.out.println("2");
                }
            }

            // 두 원이 따로 있을 때
            else{
                if(r == (r1 + r2) * (r1 + r2)){
                    System.out.println("1");
                }

                if(r < (r1 + r2) * (r1 + r2)){
                    System.out.println("2");
                }

                if(r > (r1 + r2) * (r1 + r2)){
                    System.out.println("0");
                }
            }
        }
    }
}