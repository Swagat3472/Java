import java.util.Random;
import java.util.Scanner;
public class Exe2RpS {
    public static void main(String[] agar){
        Scanner sc = new Scanner(System.in);

        Random ra = new Random();
        System.out.println("Prass [1] for Rock.");
        System.out.println("Prass [2] for Pepar.");
        System.out.println("Prass [3] for Scissor.");
        int user = sc.nextInt();

        int comp = ra.nextInt(1,4);

        if(user == 1){
            System.out.println("your choise: Rock.");
        }else if(user == 2){
            System.out.println("Your choice: Pepar.");
        }else{
            System.out.println("Your choice: Scissor.");
        }

        if(comp == 1){
            System.out.println("Computer choise: Rock.");
        }else if(comp == 2){
            System.out.println("Computer choice: Pepar.");
        }else{
            System.out.println("Computer choice: Scissor.");
        }
        
        if(user == comp){
            System.out.println("Draw");
        }else if(user == 1 && comp == 3 || user == 2 && comp == 1 || user == 3 && comp == 2){
            System.out.println("Congratulation, You Win.");
        }else{
            System.out.println("Boooo, You Lose Try again");
        }
        
        sc.close();
        
    }
}
