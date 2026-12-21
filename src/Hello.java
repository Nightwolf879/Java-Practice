import java.util.Scanner;

public class Hello {
    static int square(int n) {
        return n * n;
    }

    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("Square = "+ square(n));
        sc.close();
    }
}
