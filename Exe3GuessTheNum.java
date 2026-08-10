import java.util.Random;
import java.util.Scanner;

public class Exe3GuessTheNum {
    public static void main(String[] args) {
    
    System.out.print("Guess The Number.");
    int a = RNum();
    int b = takeUserInput();
    boolean x = false;
    int y = 0;
    do{
        if(b==a){
            System.out.println("congratulation.");
            x = true;

        }else if(b>a){
            System.out.println("The number is smaller than yours.");
            b = takeUserInput();
            y++;

        }else{
            System.out.println("The number is Bigger than yours.");
            b = takeUserInput(); y++;
        }
    }while(x == false);

    if(y <= 1){
        System.out.println("You are a grate Plyar.");

    }else{System.out.println("You Could do better.");}
    
}
    public static int takeUserInput(){
        Scanner in = new Scanner(System.in);
        int i = in.nextInt();
        in.close();
        return i;
    }
    static int RNum(){
        Random ra = new Random();

        int num = ra.nextInt(1,100);
        return num;

    }
}
