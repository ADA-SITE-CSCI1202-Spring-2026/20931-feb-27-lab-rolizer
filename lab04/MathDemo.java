import java.util.Scanner;
public class MathDemo {

    public static int min(int a, int b) {
        int min = a;
        if (a > b) {
            min = b;
        } else {
            min = a;
        }
        return min;
    }

    public static int max(int a, int b) {
        int max = a;
        if (a < b) {
            max = b;
        } else {
            max = a;
        }
        return max;
    }

    public static int sum(int[] args){
        int sum = 0;
        for(int i : args){
            sum+=i;
        }
        return sum;

    }

    public static float mean(int[] args){
        if (args.length == 0) {
                return 0;
        }
        return (float) sum(args)/args.length;
    }

    public static int factorial(int n){
        int res = 1;
        for(int i = 1; i<n; i++){
            res*=i;
        }
        return res;
    }



    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many numbers in array: ");

        int size = scanner.nextInt();

        int[] numbers = new int[size];

        for(int i = 0; i<size; i++){
            numbers[i] = scanner.nextInt();
        }
        
        System.out.println("Min: " + min(3, 10));
        System.out.println("Max: " + max(3, 10));
        System.out.println("Sum: " + sum(numbers));
        System.out.println("Mean: " + mean(numbers));
        System.out.println("Factorial of 10: " + factorial(10));



        //F. What would be the advantage of defining these methods as static?
        // Shortly, we can call them without creating an object.





        scanner.close();
    }
}