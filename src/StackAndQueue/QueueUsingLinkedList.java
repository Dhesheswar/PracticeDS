package StackAndQueue;

import java.util.LinkedList;
import java.util.List;

public class QueueUsingLinkedList {
    LLNode head= null;
    LLNode tail= null;
    private int size = 0;

    public void push(int data){
        LLNode newNode = new LLNode(data);
        if(head == null){
            head = newNode;
            tail = newNode;
            size++;
            return;
        }
        tail.next = newNode;
        tail = newNode;
        size++;
    }

    public void pop(){
        if(tail == null){
            System.out.println("Queue is empty");
            return;
        }
        if(head == tail){
            head = null;
            tail = null;
            size--;
            return;
        }
        LLNode temp = head;
        head = head.next;
        temp.next = null;
        size--;
    }

    public int top(){
        if(tail == null){
            System.out.println("Queue is empty");
            return -1;
        }
        return head.data;
    }

    public int size(){
        return size;
    }

    public void display(){
        LLNode temp = head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp =temp.next;
        }
        System.out.println();
    }
}
