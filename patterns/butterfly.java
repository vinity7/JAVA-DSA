// public class butterfly {
//     public static void butterfly(int n) {
//         // Upper half of the butterfly
//         for (int i = 1; i <= n; i++) {
//             // Stars on left
//             for (int j = 1; j <= i; j++) {
//                 System.out.print("*");
//             }
//             // Spaces in middle
//             for (int j = 1; j <= 2 * (n - i); j++) {
//                 System.out.print(" ");
//             }
//             // Stars on right
//             for (int j = 1; j <= i; j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }

//         // Lower half of the butterfly
//         for (int i = n; i >= 1; i--) {
//             // Stars on left
//             for (int j = 1; j <= i; j++) {
//                 System.out.print("*");
//             }
//             // Spaces in middle
//             for (int j = 1; j <= 2 * (n - i); j++) {
//                 System.out.print(" ");
//             }
//             // Stars on right
//             for (int j = 1; j <= i; j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }

//     public static void main(String[] args) {
//         butterfly(4);
//     }
// }
