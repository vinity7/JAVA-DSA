public class arraypractice{
    public static int max(int arr[]){
        int val=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>val){
                val=arr[i];
            }
        }
        return val;
    }

    public static void reverse(int arr[]){
        int left=0 ,right=arr.length-1;
        while(left<right){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }



    }
    public static int secondmax(int arr[]){
        int max=Integer.MIN_VALUE;
        int secondmax=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                secondmax=max;
                max=arr[i];
            }
            else if(arr[i]>secondmax && arr[i]!=max){
                secondmax=arr[i];
            }

        }
        return secondmax;
        
    }
    public static void main(String args[]){
        int[] arr={10,46,70,65,70};
        System.out.println("the max element is"+ max(arr));
        System.out.println("the reverse element is");
        reverse(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        System.out.println("the second max element is"+secondmax(arr));

    }
}