import java.util.*;
public class first {

    public static int trgt(int number[]){
        int target=9;
        for(int i=0;i<number.length;i++){
            for(int j=i+1;j<number.length;j++){
                if(number[i]+number[j]==target){
                    System.out.println("the target is at index "+i+","+j);
                }
            }
        }
        return -1;
    }

    public static int stocks(int arr[]){
        int profit=0;
        int maxp=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                profit=arr[j]-arr[i];
                if(profit>maxp){
                    maxp=profit;
                }
            }
        }
        return maxp;
    }
    public static void main(String args[]){
        // int[] number={2,7,11,15};
        // trgt(number);
        int[] arr={7,1,2,4,5,6};
        System.out.println(" THE MAXIMUM PROFIT IS"+ stocks(arr));

    }
}
