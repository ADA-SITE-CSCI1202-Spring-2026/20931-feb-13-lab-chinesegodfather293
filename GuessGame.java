import java.util.Scanner;
public class GuessGame {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int n = (int)(Math.random()*a)+1;
        int g = -1;
        int score = -1;
        while(g != n){
            g = scan.nextInt();
            score++;
            if (g == n){
                continue;
            }
            if (g<n){
                System.out.println("Go higher");
            }
            else{
                System.out.println("Go lower");
            }
        }
        System.out.println("Congrats u got " + score + " lose score!");
        scan.close();

    }
}
