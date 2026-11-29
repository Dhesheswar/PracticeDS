package StackAndQueue;

import java.util.LinkedList;
import java.util.List;

public class StackUsingLinkedList {
    LLNode top = null;
    private int size = 0;

    public void push(int data){
        LLNode newNode = new LLNode(data);
        if(top == null){
            top = newNode;
            size++;
            return;
        }
        newNode.next = top;
        top = newNode;
        size++;
    }

    public void pop(){
        if(top == null){
            System.out.println("stack is empty");
            return;
        }
        if(top.next == null){
            top = null;
            size--;
            return;
        }
        LLNode temp = top;
        top = top.next;
        temp.next = null;
        size--;
    }

    public int top(){
        if(top == null){
            return -1;
        }
        return top.data;
    }

    public int size(){
        return size;
    }

    public void display(){
        LLNode temp = top;
        while(temp != null){
            System.out.print(temp.data+"->");
            temp =temp.next;
        }
        System.out.println();
    }
}
