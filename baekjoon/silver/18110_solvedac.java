/*
 * [백준 silver] solved.ac
 * https://acmicpc.net/problem/18110
 */

import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int[] level = new int[31];

        for(int i = 0; i < n; i++){
            int num = Integer.parseInt(br.readLine());
            level[num] += 1;
        }

        int num = (int) Math.round(n * 15 / 100.0);

        int count = 0;

        while(count != num){
            for(int i = 0; i < 31; i++){
                if(level[i] != 0){
                    level[i] -= 1;
                    count++;
                    break;
                }
            }
        }

        count = 0;

        while(count != num){
            for(int i = 30; i > 0; i--){
                if(level[i] != 0){
                    level[i] -= 1;
                    count++;
                    break;
                }
            }
        }

        int answer = 0;

        for(int i = 0; i < 31; i++){
            answer += level[i] * i;
        }

        System.out.println((int) Math.round(answer / (double) (n - (num * 2))));
    }
}