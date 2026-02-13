public class RollingDie {
    public static void main(String[] args) {
        for (int i = 0;i<10;i++){
            if ((int)(Math.random()*2)==1){
                System.out.println((int)(Math.random()*4)+1);
            }
            else{
                System.out.println((int)(Math.random()*2)+5);
            }
        }
    }
}
