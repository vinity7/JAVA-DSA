import javax.sql.rowset.spi.SyncResolver;

public class spiral{
    public static void printSpiral(int matrix[][]){
        int startrow=0;
        int startcolumn=0;
        int endrow=matrix.length-1;
        int endcolumn=matrix[0].length-1;
        while(startrow<=endrow && startcolumn<=endcolumn){
            //top
            for(int j=startcolumn;j<=endcolumn;j++){
                System.out.print(matrix[startrow][j]+" ");
            }
            //right
            for(int i=startrow+1;i<=endrow;i++){
                System.out.print(matrix[i][endcolumn]+" ");
            }
            //bottom
            for(int j=endcolumn-1;j>=startcolumn;j--){
                System.out.print(matrix[endrow][j]+" ");
            }
            //left
            for(int i=endrow-1;i>=startrow+1;i--){
                System.out.print(matrix[i][startcolumn]+" ");
            }
            startrow++;
            startcolumn++;
            endrow--;
            endcolumn--;
        }
        
    }

    public static int diagonalsum(int matrix[][]){
        int sum=0;
        // for(int i=0;i<matrix.length;i++){
        //     for(int j=0;j<matrix[0].length;j++){
        //         if(i==j){
        //             sum+=matrix[i][j];

        //         }
        //         else if(i+j==matrix.length-1){
        //             sum+=matrix[i][j];
        //         }

        //     }
        // }
        // return sum;

        for(int i=0;i<matrix.length-1;i++){
            sum +=matrix[i][i];
            if(i!= matrix.length-1-i){
                sum+=matrix[i][matrix.length-1-i];
            }
        }
        return sum;

    }
    public static void main(String args[]){
            //initializing the matrix and ptaking input in it
        int matrix[][]={ {1,2,3,4},
                          {5,6,7,8},
                            {9,10,11,12},
                            {13,14,15,16}};

        // printSpiral(matrix);
       System.out.println(diagonalsum(matrix)); 
    }
   
       
}