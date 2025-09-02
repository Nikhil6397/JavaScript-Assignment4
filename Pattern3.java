//      1
//     121
//    12321
//   1234321
//  123454321
// 12345654321

import java.util.Scanner;

public class Pattern3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of num: ");
        int num = sc.nextInt();
        for (int i = 1; i <= num; i++) {
            for (int j = 1; j < num - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i; k++) {
                System.out.print(k);
            }
            for (int x = i - 1; x >= 1; x--) {
                System.out.print(x);
            }
            System.out.println();
        }
    }

}
