//Calculate Percentage of Student who give 5 sub of 100 marks.
import java.util.Scanner;

public class PresentCalculeter {
    public static void main(String[] args) {
        Scanner pc = new Scanner(System.in);

        System.out.println("Enter Your marks of S1: ");
        int a = pc.nextInt();
        System.out.println("Enter marks of S2: ");
        int b = pc.nextInt();
        System.out.println("Enter marks of S3: ");
        int c = pc.nextInt();
        System.out.println("Enter marks of S4: ");
        int d = pc.nextInt();
        System.out.println("Enter marks of S5: ");
        int e = pc.nextInt();

        double tot = (a + b + c + d + e);
        System.out.println(tot);
        double per = (tot / 5.0);
        System.out.println("Is: "+ per);

        pc.close();
        
    }

}
