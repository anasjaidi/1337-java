import java.util.Scanner;

public  class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();

        if (number < 0) {
            System.err.println("IllegalArgument");
            return;
        }

        int iterations = 0;

        int i = 2;

        boolean prime = true;

        while   (i * i <= number) {
            iterations += 1;

            if (number % i == 0) {
                prime = false;
                break;
            }
            i++;
        }

        System.out.print(prime);
        System.out.print(iterations);

    }
}
