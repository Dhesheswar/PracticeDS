package StackAndQueue;

public class Main {
    public static void main(String[] args) {
        //StackUsingArrays st = new StackUsingArrays(10);
        //StackUsingLinkedList st = new StackUsingLinkedList();
        //QueueUsingLinkedList st = new QueueUsingLinkedList();
        //StackUsingQueue st = new StackUsingQueue();
        QueueUsingStack st = new QueueUsingStack();
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        st.display();
        st.pop();
        st.display();
        System.out.println(st.top());
        System.out.println(st.size());
    }
}
