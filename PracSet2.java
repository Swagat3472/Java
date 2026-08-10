import java.util.Scanner;
public class PracSet2 {
        public static void main(String[] args) {
        /* // Encreypat
            char Grede = 'A';

            char a = (char)(Grede + 8);
            System.out.println("Encreypated Grade is: "+a); 

            // Decreypat
            char b = (char)(a - 8);
            System.out.println("Decreypated Grade is: "+b);
        */
            
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter number to check if grater or not: ");
            int a = sc.nextInt();
            System.out.println(compare(a));

           sc.close();  

        }
        
// Find weather the user number is greater than given number(given No.is 53)
        
        public static String compare(int num){
            if(num>53) return "The Entered No. "+num+" is Greater than 53.";
            else if (num == 53) return "Both are equle.";
            else return num +" is not greater than 53.";
        }
}
