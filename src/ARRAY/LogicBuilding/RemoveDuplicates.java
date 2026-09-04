package ARRAY.LogicBuilding;

import java.util.Arrays;
import java.util.TreeSet;

public class RemoveDuplicates {

    public  static  void brute(int[] arr,int n){
        TreeSet<Integer> ts=new TreeSet<>();
        for (int i = 0; i < arr.length; i++) {
            ts.add(arr[i]);
        }
        System.out.println(ts.size());
    }

    public static  void optimal(int[] arr,int n){

        int j=0;
        for (int i = 1; i < n; i++) {
            if(arr[i]!=arr[j]) {
                arr[j + 1] = arr[i];
                j++;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
    public static void main(String[] args) {
        int[] arr={1,1,2,4,4,5,7};
        int n=arr.length;
        optimal(arr,n);

        brute(arr,n);
    }
}
