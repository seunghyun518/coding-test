/*
 * [백준 silver] 괄호
 * https://acmicpc.net/problem/9012
 */

import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine());

        for(int i = 0; i < t; i++){
            Stack<String> st = new Stack<>();
            String str = br.readLine();

            boolean flag = false;

            for(int j = 0; j < str.length(); j++){
                char ch = str.charAt(j);

                // 여는 괄호일 때, stack에 추가
                if(ch == '('){
                    st.push("(");
                }

                // 닫는 괄호일 때, 스택이 비어있으면 잘못됨, 스택이 비어있지 않으면 하나 빼고 다음으로
                else{
                    if(st.isEmpty()){
                        System.out.println("NO");
                        flag = true;
                        break;
                    }
                    else{
                        st.pop();
                    }
                }
            }

            if(flag){
                continue;
            }

            if(st.isEmpty()){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}