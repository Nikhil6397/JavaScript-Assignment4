// A
// B C
// D E F
// G H I J
// K N M N O
// P Q R S T U

import java.util.Scanner;

public class Pattern2 {

    public static void pattern(int num) {
        int count = 65;
        for (int i = 1; i <= num; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print((char) (count++) + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter num value: ");
        int n = sc.nextInt();
        pattern(n);

    }
}
