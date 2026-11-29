package StackAndQueue;

import java.util.LinkedList;
import java.util.Queue;

public class StackUsingQueue {
    Queue<Integer> queue = new LinkedList<>();

    public void push(int data){
        int n = queue.size();
        queue.add(data);
        for(int i = 0;i<n;i++){
            queue.add(queue.poll());
        }
    }

    public void pop(){
        if(queue.isEmpty()){
            return;
        }
        queue.poll();
    }

    public int top(){
        if(queue.isEmpty()) return -1;
        return queue.peek();
    }

    public int size(){
        return queue.size();
    }

    public void display(){
        for(int i : queue){
            System.out.print(i+"->");
        }
        System.out.println();
    }
}
