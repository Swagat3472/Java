import java.util.Scanner;
public class scan{
    public static void main (String[] arga){
        System.out.println("Heyyy");

        Scanner jk = new Scanner(System.in);
        // System.out.println("Enter Number 1: ");
        // int b = jk.nextInt();
        // System.out.println("Enter Number 2; ");
        // int a = jk.nextInt();
        // System.out.println("Sum is: "+a+b);

        String og = jk.nextLine();
        System.out.println(og);  
        jk.close();

    }
}