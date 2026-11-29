package StackAndQueue;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Stack;

public class BalancedParenthesis {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("src/input.txt"));
        String str = sc.nextLine();
        boolean result = isValid(str);
        System.out.println(result);
    }

    public static boolean isValid(String str){
        Stack<Character> st = new Stack<>();
        for(int i = 0 ; i< str.length();i++) {
            char ch = str.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']'){
                if (st.isEmpty()) return false;
                char temp = st.pop();
                if (ch == ')' && temp != '(') {
                    return false;
                } else if (ch == ']' && temp != '[') {
                    return false;
                } else if (ch == '}' && temp != '{') {
                    return false;
                }
            }
        }
        return st.isEmpty();
    }
}
