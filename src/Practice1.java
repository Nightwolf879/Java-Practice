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

// public class Practice1 {
//     static double toFahrenheit(double c) {
//         double f = c * 9/5 + 32;
//         return (double) f;
//     }
//     public static void main(String [] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter Temperature: ");
//         int temp = sc.nextInt();
//         System.out.println("Temperature : "+toFahrenheit(temp));
//         sc.close();
//     }
    
// }

// public class Practice1 {
//     static long factorial(int n){
//         long result = 1;
//         for(int i = 1 ; i <= n ; i++){
//             result *= i;
//         }
//         return result;
//     }
//     public static void main(String [] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter a number: ");
//         int temp = sc.nextInt();
//         System.out.println("Factorial : "+factorial(temp));
//         sc.close();
//     }
// }

// public class Practice1{
//     static boolean isPrime(int n) {
//         if(n < 2){
//             return false;
//         }
//         for(int i = 2 ; i < n ; i++){
//             if(n % i == 0){
//                 return false;
//             }
//         }
//         return true;
//     }

//     public static void main(String[] args) {
//         for(int i = 1; i < 50; i++){
//             if(isPrime(i)){
//                 System.out.println(i + " ");
//             }
//         }
//     }
// }
// import java.util.Scanner;

// public class Practice1{
//     static int findMax(int[] arr){
//         int max = arr[0];
//         for(int i = 1 ; i < arr.length; i++){
//             if(arr[i] > max) {
//                 max = arr[i];
//             }
//         }
//         return max;
//     }

//     static int findMin(int[] arr){
//         int min = arr[0];
//         for(int i = 1 ; i < arr.length; i++){
//             if(arr[i] < min){
//                 min = arr[i];
//             }
//         }
//         return min;
//     }

//     static double findAverage(int[] arr){
//         int sum = 0;
//         for(int i = 0 ; i < arr.length ; i++){
//             sum += arr[i];
//         }
//         return (double) sum/arr.length;
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int[] arr = new int[5];
//         System.out.println("Enter 5 numbers: ");
//         for(int i = 0 ; i < arr.length ; i++){
//             arr[i] = sc.nextInt();
//     }
    
//     System.out.println("Max Number in array: "+findMax(arr));
//     System.out.println("Min number in array: "+findMin(arr));
//     System.out.println("Average of array: "+findAverage(arr));
//     sc.close();
// }
// }


// import java.util.Scanner;

// public class Practice1{
//     static String reverse(String s){
//         String result = "";
//         for(int i = s.length() - 1 ; i >= 0 ; i--){
//             result += s.charAt(i);
//         }
//         return result;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter a String: ");
//         String temp = sc.nextLine();
//         String reversed = reverse(temp);
//         System.out.println("Reverse is: "+reverse(temp));

//         if(reversed.equals(temp)){
//             System.out.println("It is a Palindrome");
//         }
//         else{
//             System.out.println("Not a Palindrome");
//         }
//     }
// }

// import java.util.Scanner;

// public class Practice1{
//     static int[] fibonacci(int n){
//         int[] fib = new int[n];
//         if(n >= 2){
//             fib[1] = 1;
//         }
//         for(int i = 2 ; i < n ; i++){
//             fib[i] = fib[i - 1] + fib[i - 2];
//         }
//         return fib;
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter a number: ");
//         int n = sc.nextInt();
//         int[] result = fibonacci(n);
//         for(int i = 0; i < result.length ; i++){
//             System.out.print(result[i] + " ");
//         }
//         sc.close();
//     }
// }

import java.util.Scanner;

public class Practice1{
    static boolean isArmstrong(int n){
        int temp = n;
        int count = 0;
        while(temp >  0){
            temp /= 10;
            count++;
        }
        temp = n;
        int sum = 0;
        while(temp > 0){
            int digit = temp % 10;
            sum += (int) Math.pow(digit, count);
            temp /= 10;
        }
        return sum == n;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        if(isArmstrong(num)){
            System.out.println("Is an Armstrong");
        }
        else{
            System.out.println("Not an Armstrong");
        }
        sc.close();
    }
}