import java.util.Scanner;
public class abuela {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insert number of cases: ");
        int cases = sc.nextInt();
        for (int i = 0; i < cases; i++) {
            String firstName = sc.next();
            int quantity = sc.nextInt();
            for (int j = 0; j < quantity; j++) {
                sc.next();
            }
            if(firstName.equals("Juanita")){
                System.out.println("TRUE");

            }else{
                System.out.println("FALSE");
            }
        }
        System.out.println("que rico las abuelas :p");
    }
}
