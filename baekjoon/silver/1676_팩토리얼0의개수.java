/*
 * [백준 silver] 팩토리얼 0의 개수
 * https://acmicpc.net/problem/1676
 */

import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        if(n == 0){
            System.out.println("0");
            return;
        }

        int answer = 0;

        for(int i = 1; i <= n; i++){
            int num = i;

            while(num % 5 == 0){
                num /= 5;
                answer++;
            }
        }

        System.out.println(answer);
    }
}