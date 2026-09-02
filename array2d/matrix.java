
import java.util.*;

public class matrix {


    public static boolean search(int matrix[][]){
        int key = 5;
         for(int i=0;i<matrix.length;i++){
            
            for(int j=0;j<matrix[0].length;j++){
               if(matrix[i][j]==key){
                System.out.println("the key was found at the index "+i+","+j);
                return true;
               }
            }
        }

        return false ;

    }
    public static int countOccurance(int matrix[][]){
        int key = 5;
        int count =0;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j]==key){
                    count++;
                }
            }
        }
        return count;


    }   
    public static int largestelement(int matrix[][]){
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(largest<matrix[i][j]){
                    largest=matrix[i][j];
                }
            }
        }
       
       
        return largest;
        
    }

     public static int smallestelement(int matrix[][]){
        
         int smallest=Integer.MAX_VALUE;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(smallest>matrix[i][j]){
                    smallest=matrix[i][j];
                }
            }
        }
        return smallest;
    }




    public static void main(String args[]){
        //initializing the matrix and ptaking input in it
        int matrix[][]=new int[3][3];
        int n = matrix.length,m=matrix[0].length;
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the elements of the matrix"   );
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                matrix[i][j]=sc.nextInt();

            }
        }

        //output print
        System.out.println("here is the matrix you just entered");
        for(int i=0;i<n;i++){
            
            for(int j=0;j<m;j++){
                System.out.print(matrix[i][j]+" " );
            }
            System.out.println();
        }


        search(matrix);

        System.out.println("the occurance of the specific key was "+countOccurance(matrix));
        
        System.out.println("the largest  element in the matrix is "+largestelement(matrix));

        System.out.println("the smallest  element in the matrix is "+smallestelement(matrix));
    }
}

