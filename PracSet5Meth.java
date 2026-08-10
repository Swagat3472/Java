public class PracSet5Meth {
    public static void main(String[] args){
        
        Multi(5);
        patt(4);
        System.out.println(sum(4));
        System.out.println(fibo(10));
        pattRecu(7);
        pattRec_2(5);
        System.out.println(CelToFahe(35.33));
        System.out.println(Sum_1st_Num(8));
    }

//1] WAJP to create a multiplacation table of number n.
    public static void Multi(int n){
        for(int i =1; i<=10; i++){
            System.out.format("%d x %d = %d\n",n,i,n*i);
        }
    }

//2] WAJP using funtion to print the following pattern.
//      *
//      **
//      ***
//      ****

    static void patt(int n){
        for(int i = 0; i<=n; i++){
            for(int j=n; j>=i;j--){
                System.out.print("*");
            }System.out.println("");
        }
    }

//3] WAJP to calaculate sum of 1st n nature numbers using recursion funtions.

    static int sum(int n){
        if(n==1){
            return 1;
        }else{
            return n+sum(n-1);
        }
    }

// WAJP to print nth term of fibonachi seriesusing recursion.

    static int fibo(int n){
        if(n==1){
            return 0;
        }else if(n==2){
            return 1;

        }else{
            return fibo(n-1)+fibo(n-2);
        }
    }
// Repat 2 using recursion.
// *
// **
// ***
// ****
// *****
// ******

    static void pattRecu(int n){
            if (n>0){
                pattRecu(n-1);
                for(int i =0; i<n;i++){
                    System.out.print("*");
                }System.out.println();
            }
    }
// Repat 4 using Recursion.
// *****
// ****
// ***
// **
// *

    static void pattRec_2(int n){
        for(int i= n; i>0; i--){
            System.out.print("*");

        }System.out.println();
            if(n>0){
                pattRec_2(n-1);}
    }

// WAJF to convert celsius tempreture into fahenheit.
    static Double CelToFahe(double t){
        return (t * 9/5)+32;
    }

// Repeat 3 with iterative approch.

    static int Sum_1st_Num(int n){
        int sum = 0;
        for(int i = 1; i<=n; i++){
            sum = sum + i; 
        }
        return sum;
    }

}