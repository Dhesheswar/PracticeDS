package StackAndQueue;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Stack;

public class AestriodCollisions {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("src/input.txt"));
        int n = sc.nextInt();
        int[] aestroids = new int[n];
        for(int i=0;i<n;i++){
            aestroids[i] = sc.nextInt();
        }
        int[] result = findAestriodCollisions(aestroids);
        for(int i=0;i< result.length;i++){
            System.out.print(result[i]+" ");
        }
    }

    public static int[] findAestriodCollisions(int[] asteroids){
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<asteroids.length;i++){
            while(!st.isEmpty() && asteroids[i] < 0 && st.peek() > 0 && st.peek() < Math.abs(asteroids[i]) ){
                st.pop();
            }
            if(!st.isEmpty() && asteroids[i] < 0 && st.peek() > 0 && st.peek() == Math.abs(asteroids[i]) ){
                st.pop();
            }else if(st.isEmpty() ||  st.peek() < 0 || asteroids[i] > 0){
                st.push(asteroids[i]);
            }
        }
        int n = st.size();
        int[] result = new int[n];
        for(int i=0;i<n;i++){
            result[i] = st.pop();
        }
        return reverse(result);
    }

    public static int[] reverse(int[] arr){
        int left = 0;
        int right = arr.length - 1;

        while(left < right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
        return arr;
    }
}
