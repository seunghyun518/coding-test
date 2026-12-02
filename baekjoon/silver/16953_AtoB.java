/*
 * [백준 silver] A to B
 * https://acmicpc.net/problem/16953
 */

import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int count = 1;

        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());

        while(a < b){
            if(b % 2 == 1 && b % 10 != 1){
                System.out.println("-1");
                return;
            }

            else if(b % 2 == 1 && b % 10 == 1){
                b /= 10;
                count++;
            }

            else{
                b /= 2;
                count++;
            }
        }

        if(b == a) {
            System.out.println(count);
        }
        else{
            System.out.println("-1");
        }

        return;
    }
}