package ARRAY.LogicBuilding;

import java.lang.reflect.Array;
import java.util.Arrays;

public class FindMissingNum {


    public static void brute(int[] nums){
        int val=0;
        for(int i=0;i<=nums.length;i++){
            int flag=0;
            for(int j=0;j<nums.length;j++){
                if(nums[j]==i){
                    flag=1;
                    break;
                }
            }
            if(flag==0){
                val=i;
                break;
            }
        }
        System.out.println(val);
    }

    public  static  void better(int[] nums){
        int n=nums.length;
        int[] hasharr=new int[n+1];
        for (int i = 0; i <n; i++) {
            hasharr[nums[i]]=1;

        }
        for (int i = 0; i <=n; i++) {
            if(hasharr[i]==0) {
                System.out.println(i);
                break;
            }
        }
        System.out.println(Arrays.toString(hasharr));
    }
    public static void main(String[] args) {
        int[] arr={0,2,3,1,4};
//        brute(arr);
        better(arr);
    }
}
