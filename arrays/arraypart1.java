import java.util.*;

public class arraypart1 {


    // public static void update(int marks[]){
    //     for(int i=0;i<marks.length;i++){
    //         marks[i]= marks[i]+1;
    //     }
        
    //     System.out.println("phy" + marks[0]);
    //     System.out.println("chem" + marks[1]);
    // }

    // public static int indexfind(int number[],int key){
    //     for(int i = 0;i<number.length;i++){
    //         if(number[i]==key){
    //             return i;
    //         }
    //        else{
    //         System.out.println( "  at index " +i +"  is not equal to key ");
    //        }
    //     }
    //     return -1;
        
    // }
    // public static int largest(int numbers[]){
    //     int largest = Integer.MIN_VALUE;
    //     for(int i=0; i<number.length;i++){
    //         if(number[i]>largest){
    //             largest=number[i];
                
    //         }
    //     }
    //     return largest;
    // }

    public static void reverse(int numbers[]){
        int first=0; int last=numbers.length-1;
        while(first<last){

            int temp = numbers[last];
            numbers[last]=numbers[first];
            numbers[first]=temp;
            
            first++;
            last--;
        }

    }




    public static void main(String args[]) {
        // int marks[] = {96,98,100};
        // update(marks);


        // int numbers[] = { 1, 2, 3 };

        // Scanner sc = new Scanner(System.in);

        // System.out.println(" enter you marks ");

        // marks[0] = sc.nextInt();
        // marks[1] = sc.nextInt();
        // marks[2] = sc.nextInt();

        // System.out.println("phy" + marks[0]);
        // System.out.println("phy" + marks[1]);
        // System.out.println("phy" + marks[2]);

        int numbers[] = {2,4,6,8,12,14};

        // int largest = largest(number);
        // System.out.println("largest " + largest);


        // int key = 7;
        // int index = indexfind(number, key);

        // if (index != -1) {
        //     System.out.println("key is at index " + index);
        // } else {
        //     System.out.println("key nahi h bhai");
        // }

        reverse(numbers);
        for(int i=0;i<numbers.length;i++){
            System.out.print(numbers[i]+" ");
        }
        System.out.println();

    }
}