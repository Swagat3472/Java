
public class Loops {
    public static void main(String[] args){
        
// WAP to print pattern
       /*  int n = 4;
        
        for(int i = 0 ;i < n; i++ ){
            for(int j = i; j<n; j++){
                System.out.print("*");
            }
            System.out.println("");
        }*/

// WAP to calculate sum of 1st n even natural numbers.

       /*int n = 2;
        int sum = 0;
        for(int i= 0;i<= n; i++){
            sum = sum +(2*i);

        }
        System.out.println(sum);
        */
// WAP to print multiplication table of given n number.

        // int n = 29;
        // for(int i = 1; i<=10; i++){
        //     System.out.println(n+" * "+i+" = "+n*i);
        // }
    
//WAP to print multiplication table of 10 in revers order.
        
        // int n = 10;
        // for( int i= n; i>=1; i--){
        //     System.out.println(n+" * "+i+" = "+n*i);
        // }
// WAP to find factorial of given number using for loop.

       /* int n = 9;
        int fac = 1;
        for(int i = n; i >= 1; i--){
            fac = fac * i;
            // System.out.println(i);
        }
        System.out.println(fac);
        */

// WAP to print A to Z.

       /*for(char c = 'A'; c<='Z'; c++){
            System.out.print(c);
        }*/

//Write a program to find the value of one number raised to the power of another

        int x = 2;
        int p = 11;
        int num = 1;

        for( int i = 1; i<=p; i++)
        {
            num = num* x;
        }
        System.out.println(num);
    }
}
