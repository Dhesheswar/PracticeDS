package StackAndQueue;

import java.util.Stack;

public class QueueUsingStack {
    Stack<Integer> s1 = new Stack<>();
    Stack<Integer> s2 = new Stack<>();

    public void push(int data){
        while(!s1.isEmpty()){
            s2.push(s1.pop());
        }
        s1.push(data);
        while(!s2.isEmpty()){
            s1.push(s2.pop());
        }
    }

    public void pop(){
        s1.pop();
        return;
    }

    public int top(){
        return s1.peek();
    }

    public int size(){
        return s1.size();
    }

    public void display(){
        for(int i : s1){
            System.out.print(i+"->");
        }
        System.out.println();
    }
}
