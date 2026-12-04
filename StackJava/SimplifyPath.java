package StackJava;

import java.util.*;

public class SimplifyPath {

    public static void main(String[] args) {

        String str = "/a/./b/../../c/";

        String res = Simplify(str);

        System.out.println(res);
    }

    static String Simplify(String A) {

        Stack<String> st = new Stack<>();

        String res = "";

        int len__A = A.length();

        for(int i = 0; i < len__A; i++) {

            String dir = "";

            while(i < len__A && A.charAt(i) == '/')
                i++;

            while(i < len__A && A.charAt(i) != '/') {

                dir += A.charAt(i);

                i++;
            }

            if(dir.equals("..")) {

                if(!st.empty())
                    st.pop();
            }

            else if(dir.equals(".")) {

                continue;
            }

            else if(dir.length() != 0) {

                st.push(dir);
            }
        }

        Stack<String> st1 = new Stack<>();

        while(!st.empty()) {

            st1.push(st.pop());
        }

        while(!st1.empty()) {

            res += "/" + st1.pop();
        }

        return res;
    }
}