import java.util.Scanner;

public class TaylorSin {

    public static long fact (int n){
        long f = 1;
        for (int i = 1;i<=n;i++){
            f *= i;
        }
        return f;
    }
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        double x = scan.nextFloat();
        int n = scan.nextInt();
        double sum = 0;
        for (int i = 0; i<=n;i++){
            double t = Math.pow(x, 2*i+1);
            t = t/fact(2*i+1);
            t*= Math.pow(-1,i);
            sum +=t;
        }
        System.out.println(sum);
        System.out.println(Math.sin(x));
        scan.close();
    }
}
