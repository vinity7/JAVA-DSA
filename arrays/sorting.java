import java.util.Arrays;
import java.util.Collections;

public class sorting {
    public static void bubblesort(int numbers[]){
        for(int turn=0;turn<numbers.length-1;turn++){
            for(int j=0;j<numbers.length-1-turn;j++){
                if(numbers[j]>numbers[j+1]){
                    int temp = numbers[j];
                    numbers[j]=numbers[j+1];
                    numbers[j+1]=temp;
                }
            }
            
        }
    }
    public static void printarr(Integer numbers[]){
        for(int i=0;i<numbers.length;i++){
            System.out.print(numbers[i]);
        }   
        System.out.println();
    }
    public static void selectionsort(int numbers[]){
        for(int i=0;i<numbers.length;i++){
            int minpoint=i;
            for(int j=i+1;j<numbers.length;j++){
               if(numbers[j]<numbers[minpoint]){
                   minpoint=j;
               } 
            } 
            int temp = numbers[i];
            numbers[i]=numbers[minpoint];
            numbers[minpoint]=temp;
        }
    }
    public static void insertionsort(int numbers[]){
        for(int i=1;i<numbers.length;i++){
            int curr=numbers[i];
            int j=i-1;
            while(j>=0 && numbers[j]>curr){
                numbers[j+1]=numbers[j];
                j--;
            }
            numbers[j+1]=curr;
        }
    }

    public static void countingsort(int numbers[]){
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<numbers.length;i++){
            largest=Math.max(largest,numbers[i]);
        }
        int count[]=new int[largest+1];
        for(int i=0;i<numbers.length;i++){
            count[numbers[i]]++;    
        }
        int j=0;
        for(int i=0;i<count.length;i++){
            while (count[i] > 0) {
                numbers[j] = i;  // Store the number
                j++;             // Move to next spot in array
                count[i]--;  
            }   
        }
    }       
    public static void main(String args[]){
        Integer numbers[]={6,4,5,8,8,9,1};
        // bubblesort(numbers);
        // selectionsort(numbers);
        // insertionsort(numbers);
            
        Arrays.sort(numbers);
        // Arrays.sort(numbers,0,4);
        Arrays.sort(numbers,Collections.reverseOrder());
        printarr(numbers);
        
    }   
}
