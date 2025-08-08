import java.util.Scanner;

public  class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();

        if (number < 0) {
            System.err.println("IllegalArgument");
            return;
        }
        int i = 2;
        while   (i < Math.sqrt(number)) {
            if (number % i == 0) {
                System.out.println(i);
                break;
            }
            i++;
        }

    }
}