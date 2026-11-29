package StackAndQueue;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class NextGreaterElement2 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("src/input.txt"));
        ArrayList<Integer> arr1 = new ArrayList<>();
        while(sc.hasNextInt()){
            arr1.add(sc.nextInt());
        }
        int[] arr = new int[arr1.size()];
        for(int i = 0;i<arr1.size();i++){
            arr[i] = arr1.get(i);
        }
        findNextGreaterElement2(arr);
    }

    public static void findNextGreaterElement2(int[] nums){
        int[] result = new int[nums.length];
        Stack<Integer> st = new Stack<>();
        int n= nums.length;
        for(int i = 2*n-1 ;i>=0;i--) {
            int index = i%n;
            while(!st.isEmpty() && st.peek() <= nums[index]){
                st.pop();
            }
            if(i<n){
                if(st.isEmpty()){
                    result[i] = -1;
                }else{
                    result[i] = st.peek();
                }
            }
            st.push(nums[index]);
        }
        System.out.println();
        for(int i: result){
            System.out.print(i+" ");
        }
    }
}
