package StackAndQueue;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class NextGreaterElement {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("src/input.txt"));
        ArrayList<Integer> arr = new ArrayList<>();
        while(sc.hasNextInt()){
            arr.add(sc.nextInt());
        }
        findNextGreaterElement(arr);
        System.out.println();
        for(int i: arr){
            System.out.print(i+" ");
        }
    }

    public static void findNextGreaterElement(ArrayList<Integer> nums){
        ArrayList<Integer> result = new ArrayList<>();
        Stack<Integer> st = new Stack<>();

        for(int i = nums.size()-1 ;i>=0;i--) {
            while(!st.isEmpty() && st.peek() <= nums.get(i)){
                st.pop();
            }
            if(st.isEmpty()){
                result.add(-1);
            }else{
                result.add(st.peek());
            }
            st.push(nums.get(i));
        }
        System.out.println();
        for(int i: result){
            System.out.print(i+" ");
        }
    }
}
