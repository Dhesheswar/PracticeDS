package StackAndQueue;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class NextGreaterElement1 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("src/input.txt"));
        int n1 = sc.nextInt();
        int[] nums1 = new int[n1];
        for (int i = 0; i < n1; i++) {
            nums1[i] = sc.nextInt();
        }
        int n2 = sc.nextInt();
        int[] nums2 = new int[n2];
        for (int i = 0; i < n2; i++) {
            nums2[i] = sc.nextInt();
        }

        int[] res = nextGreaterElement(nums1,nums2);
        for(int i=0;i<res.length;i++){
            System.out.print(res[i]+ " ");
        }
    }
    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
        ArrayList<Integer> nextGElement = findNextGreaterElement(nums2);
        int[] result = new int[nums1.length];
        int index=0;
        for(int i=0;i<nums1.length;i++){
            for(int j=0;j<nums2.length;j++){
                if(nums1[i] == nums2[j]){
                    result[index++] = nextGElement.get(j);
                    break;
                }
            }
        }
        return result;
    }
    public static ArrayList<Integer> findNextGreaterElement(int[] nums){
        ArrayList<Integer> result = new ArrayList<>();
        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < nums.length; i++){
            result.add(-1);
        }

        for(int i = nums.length-1;i>=0;i--) {
            while(!st.isEmpty() && st.peek() <= nums[i]){
                st.pop();
            }
            if(st.isEmpty()){
                result.set(i, -1);
            } else {
                result.set(i, st.peek());
            }
            st.push(nums[i]);
        }
        return result;
    }
}
