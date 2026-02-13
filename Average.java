import java.util.Scanner;

public class Average {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int i = 0;
        while(scanner.hasNext()){
            int n = scanner.nextInt();
            sum +=n;
            i++;
        }
        System.out.println(sum/i);
        scanner.close();
    }
}
