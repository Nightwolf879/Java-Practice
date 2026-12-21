import java.util.Scanner;

// public class Practice1 {
//     public static void main(String [] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter your Name: ");
//         String n = sc.next();
//         System.out.println("Your age: ");
//         int age = sc.nextInt();
//         System.out.println("Your City: ");
//         String c = sc.next();
//         System.out.println("Name : "+n);
//         System.out.println("Age : "+age);
//         System.out.println("City : "+c);
//         sc.close();
//     }
// }

// public class Practice1 {
//     static int add(int n1, int n2) {
//         return n1 + n2;
//     }

//     static int sub(int n1, int n2) {
//         return n1 - n2;
//     }

//     static int mul(int n1, int n2) {
//         return n1 * n2;
//     }

//     static double div(int n1, int n2) {
//         return (double) n1/n2;
//     }
//     public static void main(String [] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter two number: ");
//         int n1 = sc.nextInt();
//         int n2 = sc.nextInt();

//         System.out.println("Sum = "+add(n1, n2));
//         System.out.println("Difference = "+sub(n1, n2));
//         System.out.println("Product = "+mul(n1, n2));
//         System.out.println("Quotient = "+div(n1, n2));
//         sc.close();
//     }

// }


// public class Practice1 {
//     public static void main(String [] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter a number: ");
//         int num = sc.nextInt();

//         if(num % 2 == 0) {
//             System.out.println("Even");
//         }
//         else{
//             System.out.println("Odd");
//         }
//         sc.close();
//     }
// }

public class Practice1 {
    static double toFahrenheit(double c) {
        double f = c * 9/5 + 32;
        return (double) f;
    }
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Temperature: ");
        int temp = sc.nextInt();
        System.out.println("Temperature : "+toFahrenheit(temp));
    }
}