/*
 * [백준 silver] 팰린드롬 만들기
 * https://acmicpc.net/problem/1213
 */

import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        String str = br.readLine();
        int[] arr = new int[26];

        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            int n = ch - 'A';

            arr[n]++;
        }

        int isPossible = 0;

        // 총 글자의 개수가 짝수일 때,
        if(str.length() % 2 == 0){

            for(int i = 0; i < 26; i++){
                // 1개라도 홀수개인 알파벳이 있다면 불가능
                if(arr[i] % 2 != 0){
                    isPossible++;
                    break;
                }
            }

            // 불가능 처리
            if(isPossible != 0){
                System.out.println("I'm Sorry Hansoo");
                return;
            }

            // 가능 할 때 문자열 만들기
            for(int i = 25; i >= 0; i--){
                for(int j = 0; j < arr[i]; j += 2){
                    char ch = (char)(i + 'A');
                    sb.append(ch);
                    sb.insert(0, ch);
                }
            }
        }

        // 총 글자의 개수가 홀수일 때,
        else{
            int oddIdx = 0;

            // 개수가 홀수인 알파벳의 개수
            for(int i = 0; i < 26; i++){
                if(arr[i] % 2 != 0){
                    isPossible++;
                    oddIdx = i;
                }
            }

            // 개수가 홀수인 알파벳의 개수가 1개가 아니라면 불가능
            if(isPossible != 1){
                System.out.println("I'm Sorry Hansoo");
                return;
            }

            // 홀수인 알파벳 가운데로 처리
            char temp = (char)(oddIdx + 'A');
            sb.append(temp);
            arr[oddIdx]--;

            for(int i = 25; i >= 0; i--){
                for(int j = 0; j < arr[i]; j += 2){
                    char ch = (char)(i + 'A');
                    sb.append(ch);
                    sb.insert(0, ch);
                }
            }
        }

        System.out.println(sb);
    }
}