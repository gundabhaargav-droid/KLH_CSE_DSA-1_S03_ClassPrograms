import java.util.Scanner;

public class RecursivePower {
    static long power(int base, int exp) {
        if (exp == 0) {
            return 1;
        }
        return base * power(base, exp - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base: ");
        int base = sc.nextInt();
        System.out.print("Enter exponent: ");
        int exp = sc.nextInt();
        
        System.out.println(base + " to the power of " + exp + " is: " + power(base, exp));
        sc.close();
    }
}
