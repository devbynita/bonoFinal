import java.util.Scanner;
public class suma {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Insert a number: ");
        long n = sc.nextLong();
        while(true){
            if(n == 0){
                break;
            }
            long sum = 0;
            long temp = n;
            long divisor= 1;
            while(temp>0) {
                temp = temp/10;
                divisor = divisor*10;
            }
            for(long d=10; d<=divisor; d*=10){
                sum += n%d;
            }
            System.out.println(sum);
            n = sc.nextLong();
        }
        System.out.println("all set💕");
    }
}
