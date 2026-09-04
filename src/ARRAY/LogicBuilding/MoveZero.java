package ARRAY.LogicBuilding;

import java.util.Arrays;

public class MoveZero {
    public static void  brute(int[] arr, int n){
        int[] temp=new int[n];
        int count=0;
        for(int i=0;i<n;i++){
            if (arr[i]!=0){
                temp[count]=arr[i];
                count++;
            }
        }
        for(int j=0;j<n;j++){
            arr[j]=temp[j];
        }
        System.out.println(Arrays.toString(arr));

    }

    public static void optimal(int[] arr,int n){
        int j=-1;
        for(int i=0;i<n;i++){
            if(arr[i]==0){
                j=i;
                break;
            }
        }
        if(j!=-1){
            for (int i = j+1; i < n ; i++) {
                if(arr[i]!=0){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                    j++;
                }
            }
        }

        System.out.println(Arrays.toString(arr));
    }
    public static void main(String[] args) {
        int[] arr={0,1,4,0,5,2};
        int n=arr.length;
        brute(arr,n);
    }
}
