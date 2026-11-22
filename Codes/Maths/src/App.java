import java.util.Scanner;

public class App {

    // 1. Reverse a number
    public static int reverse(int num) {
        int rev = 0;
        while (num > 0) {
            int digit = num % 10;
            rev = (rev * 10) + digit;
            num = num / 10;
        }
        return rev;
    }

    // 2. Palindrome Check
    public static boolean isPalindrome(int num) {
        return num == reverse(num);
    }

    // 3. Count Digits
    public static int countDigits(int num) {
        if (num == 0) return 1;
        int count = 0;
        while (num > 0) {
            count++;
            num = num / 10;
        }
        return count;
    }

    // 4. Prime Check (Looping up to num / 2)
    public static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    // 5. GCD (Euclidean Algorithm)
    public static int gcd(int a, int b) {
        while (b != 0) {
            int rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }

    // 6. LCM
    public static int lcm(int a, int b) {
        return (a * b) / gcd(a, b);
    }

    // 7. Armstrong Number
    public static boolean isArmstrong(int num) {
        int original = num;
        int digits = countDigits(num);
        int sum = 0;

        while (num > 0) {
            int digit = num % 10;
            int power = 1;
            for (int i = 1; i <= digits; i++) {
                power = power * digit;
            }

            sum = sum + power;
            num = num / 10;
        }

        return sum == original;
    }

    // 8. Print all Primes from 1 to N
    public static void printPrimes1ToN(int n) {
        for (int i = 1; i <= n; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter main number (n): ");
        int num = sc.nextInt();

        System.out.print("Enter second number (for GCD and LCM): ");
        int num2 = sc.nextInt();

        System.out.println("\n--- Results ---");
        System.out.println("Reversed: " + reverse(num));
        System.out.println("Is Palindrome: " + isPalindrome(num));
        System.out.println("Total Digits: " + countDigits(num));
        System.out.println("Is Prime: " + isPrime(num));
        System.out.println("Is Armstrong: " + isArmstrong(num));
        System.out.println("GCD: " + gcd(num, num2));
        System.out.println("LCM: " + lcm(num, num2));

        System.out.print("Primes from 1 to " + num + ": ");
        printPrimes1ToN(num);

        sc.close();
    }
}