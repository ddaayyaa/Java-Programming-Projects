import java.util.Scanner;
public class NumberSeriesRange {

    // Prime check
    static boolean isPrime(int n){
        if(n <= 1){
            return false;
        }
        for(int i = 2; i <= n/2; i++){
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }

    // Factorial
    static long factorial(int n){
        long fact = 1;
        for(int i = 1; i <= n; i++){
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start number: ");
        int start = sc.nextInt();

        System.out.print("Enter end number: ");
        int end = sc.nextInt();

        for(int i = start; i <= end; i++){

            System.out.println("Number: " + i);

            // Square & Cube
            System.out.println("Square: " + (i*i));
            System.out.println("Cube: " + (i*i*i));

            // Prime
            if(isPrime(i)){
                System.out.println("Prime: Yes");
            } else{
                System.out.println("Prime: No");
            }

            // Factorial
            if(i >= 0){
                System.out.println("Factorial: " + factorial(i));
            } else{
                System.out.println("Factorial: Not defined");
            }

            System.out.println("-------------------");
        }
    }
}