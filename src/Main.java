import java.util.Scanner;

public class Main {


    static void printDigits(int n) {
        if (n < 10) { System.out.println(n); return; }
        printDigits(n / 10);
        System.out.println(n % 10);
    }

    //2
    static int sumArray(int[] arr, int index) {
        if (index == arr.length) return 0;
        return arr[index] + sumArray(arr, index + 1);
    }


    static double average(int[] arr) {
        return (double) sumArray(arr, 0) / arr.length;
    }

    //3
    static boolean isPrime(int n, int divisor) {
        if (divisor * divisor > n) return true;
        if (n % divisor == 0) return false;
        return isPrime(n, divisor + 1);
    }

    //4
    static long factorial(int n) {
        if (n == 0 || n == 1) return 1;
        return n * factorial(n - 1);
    }

    //5
    static long fibonacci(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    //6
    static long power(long a, int n) {
        if (n == 0) return 1;
        return a * power(a, n - 1);
    }

    //7
    static void reverseOutput(int[] arr, int index) {
        if (index == arr.length) return;
        reverseOutput(arr, index + 1);
        System.out.print(arr[index] + " ");
    }

    //8
    static boolean isAllDigits(String s, int index) {
        if (index == s.length()) return true;
        if (!Character.isDigit(s.charAt(index))) return false;
        return isAllDigits(s, index + 1);
    }

    //9
    static int countChars(String s, int index) {
        if (index == s.length()) return 0;
        return 1 + countChars(s, index + 1);
    }

    //10
    static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    public static void main(String[] args) {
        System.out.println("Task 1:"); printDigits(5481);
        System.out.println("\nTask 2:"); System.out.println(average(new int[]{3,2,4,1}));
        System.out.println("\nTask 3:"); System.out.println(isPrime(10,2) ? "Prime" : "Composite");
        System.out.println("\nTask 4:"); System.out.println(factorial(5));
        System.out.println("\nTask 5:"); System.out.println(fibonacci(5));
        System.out.println("\nTask 6:"); System.out.println(power(2,10));
        System.out.println("\nTask 7:"); reverseOutput(new int[]{1,4,6,2}, 0);
        System.out.println("\n\nTask 8:"); System.out.println(isAllDigits("123456",0) ? "Yes":"No");
        System.out.println("\nTask 9:"); System.out.println(countChars("hello",0));
        System.out.println("\nTask 10:"); System.out.println(gcd(32,48));
    }
}