public class pairs{

    // public static void pairs(int numbers[]){
    //     for(int i=0;i<numbers.length;i++){
    //         int curr= numbers[i];
    //         for(int j=i+1;j<numbers.length;j++){
    //             System.out.print("("+ curr + ","+ numbers[j] + ")" + " ");
    //         }
    //         System.out.println();
    //     }
        

    // }

    public static void subarray(int numbers[]){
        int currsum = 0;
        int max=Integer.MIN_VALUE; 
        for(int i=0;i<numbers.length;i++){
            int start = i;
            for(int j=0;j<numbers.length;j++){
                currsum = 0;
                int end=j;
                for(int k=start;k<=end;k++){
                    // System.out.print(numbers[k]);
                    currsum+=numbers[k];
                }
                System.out.print(currsum+" ");
                
                if(currsum>max){
                    max = currsum;
                }
            }
        }
        System.out.println();
        System.out.println("maximum sum is " + max);
    }

    public static void kadanes(int numbers[]){
        int cs=0;
        int ms=Integer.MIN_VALUE;
        for(int i=0;i<numbers.length;i++){
            cs = cs+numbers[i];
            if(cs<0){
                cs=0;
            }
            if(cs>ms){
                ms=cs;
            }
            System.out.println("every min value that can be there are " +ms);
        }
        System.out.println("min summ of the subarray is "+ms);
    }
    public static void main(String args[]){
        int numbers[]={-2,1,-3,4,-1,2,1,-5,4};
        kadanes(numbers);
        

    }
}