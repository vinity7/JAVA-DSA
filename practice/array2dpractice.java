public class array2dpractice {
    public static int count(int nums[][]) {
        int key = 7;
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[0].length; j++) {
                if (nums[i][j] == key) {
                    count = count + 1;
                }
            }

        }

        return count;
    }

    public static int sum(int nums[][]) {
        int sum = 0;
        // for(int i=0;i<nums.length;i++){
        // for(int j=0;j<nums[0].length;j++){
        // if(i==nums.length-1){
        // sum+=nums[i][j];
        // }
        // }
        // }
        for (int j = 0; j < nums[1].length; j++) {
            sum += nums[1][j];
        }
        return sum;
    }

    public static void transpose(int nums[][]) {
        int row=2,column=4;
        int[][] transpose = new int [column][row];
            for(int i=0;i<row;i++){
                for(int j=0;j<column;j++){
                    transpose[j][i]=nums[i][j];
                }
            }
            
         for(int i=0;i<transpose.length;i++){
            for(int j=0;j<transpose[0].length;j++){
                System.out.print(transpose[i][j]+ " ");
            }
            System.out.println();
        }
        
    }


    public static void main(String args[]) {
        int[][] nums = { { 1, 2, 7, 7 },
                { 3, 5, 7, 6 } };
        // System.out.println("number of the 7 is "+count(nums));
        // System.out.println("sum of the 2nd row is " + sum(nums));
        transpose(nums);
         
        
    }

}
