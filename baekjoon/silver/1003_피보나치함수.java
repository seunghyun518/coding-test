/*
 * [백준 silver] 피보나치 함수
 * https://acmicpc.net/problem/1003
 */

import java.util.*;
import java.io.*;

public class Main{
    static int count0 = 0;
    static int count1 = 0;

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine());

        int[][] fi = new int[41][2];

        fi[0] = new int[] {1, 0};
        fi[1] = new int[] {0, 1};

        for(int i = 2; i < 41; i++){
            fi[i][0] = fi[i - 1][0] + fi[i - 2][0];
            fi[i][1] = fi[i - 1][1] + fi[i - 2][1];
        }

        for(int i = 0; i < t; i++){
            int n = Integer.parseInt(br.readLine());

            System.out.println(fi[n][0] + " " + fi[n][1]);
        }
    }
}