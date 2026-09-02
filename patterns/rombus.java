public class rombus {
    public static void solid_rombus(int n) {

        for (int j = 1; j <= n; j++) {

            for (int i = 1; i <= (n - j); i++) {
                System.out.print(" ");
            }
            for (int i = 1; i <= n; i++) {
                System.out.print("*");

            }
            System.out.println();
        }

    }

    public static void hollow_rombus(int n){
        for (int j = 1; j <= n; j++) {

             for (int i = 1; i <= (n - j); i++) {
                System.out.print(" ");
             }

             for(int i =1;i<=n;i++){

                if(i==1||i==n||j==1||j==n){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
             }

             System.out.println();

            }
        }

    public static void diamond(int n) {

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= (n - i); j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2*i-1); j++) {
                System.out.print("*");
            }
            
        
            System.out.println();
        }
        for(int i = n ; i>=1;i--){
              for (int j = 1; j <= (n - i); j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2*i-1); j++) {
                System.out.print("*");
            }
            System.out.println();

        }
    }

    

    

    public static void main(String[] args) {
        // solid_rombus(5);
        // hollow_rombus(5);
        diamond(100);
    }

}
