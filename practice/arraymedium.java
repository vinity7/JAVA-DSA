public class arraymedium {
    public static void lastzero(int arr[]){
        int nonzeroarr=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                arr[nonzeroarr]=arr[i];
                nonzeroarr++;
            }
        }
        for(int i=nonzeroarr;i<arr.length;i++){
            arr[i]=0;

        }
    }

    public static int missingnum(int number[],int n){
        int total = n*(n+1)/2;
        int sum=0;
        for(int i=0;i<number.length;i++){
            sum+=number[i];
        }
        return total-sum;

    }

    public static void halfsorting(int number[]){
        int mid=number.length/2;
        for(int i=0;i<mid/2;i++){
            int temp=number[i];
            number[i]=number[mid-i-1];
            number[mid-i-1]=temp;
        }
        for(int i=mid;i<number.length;i++){
            int temp=number[i];
            number[i]=number[number.length-i-1];
            number[number.length-i-1]=temp;
        }
    }
    public static void main(String args[]){
        int arr[]={1,0,2,3,0,4,0,0,5};
        lastzero(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        int number[]={1,2,4,5,6};
        int n=number.length+1;
        System.out.println("th emissing number is "+ missingnum(number,n));
    }
}
