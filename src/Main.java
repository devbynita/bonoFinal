import java.util.Scanner;
//último factorial
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insert number of cases:");
        int cases = sc.nextInt();

        System.out.println("Insert wanted factors (1-1000):");
        for (int i = 1; i <= cases; i++) {
            int num = sc.nextInt();

            int factorial = 1;
            for (int j = 1; j <= num; j++) {
                factorial *= j;
            }
            int factorialI = factorial%10;
            System.out.println(factorialI);
        }
        System.out.println("all set😊");
    }
}