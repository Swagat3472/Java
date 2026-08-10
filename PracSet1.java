// import java.util.Scanner;

import java.util.Scanner;

public class PracSet1 {
    public static void main(String[] agar){
//1] WJP to add three numbers.
        /*int q = 45;
        int w = 63;
        int e = 96;

        int sum = q + w + e;
        System.out.println("Sum is: "+sum); */



        Scanner sc = new Scanner(System.in);

      /*System.out.println("Enter Markes of S1: ");
        int S1 = sc.nextInt();

        System.out.println("Enter Marks of S2: ");
        int S2 = sc.nextInt();

        System.out.println("Enter MArks of S3: ");
        int S3 = sc.nextInt();

        int gp1 = CGPA(S1);
        int gp2 = CGPA(S2);
        int gp3 = CGPA(S3);

        double cgpa = (gp1+gp2+gp3)/3.0;

        System.out.println("CGPA is: "+cgpa);*/

    /* System.out.print("Enter Your Name: ");
        String name = sc.next();
        
        System.out.println(Greet(name));*/
        
      /*System.out.print("Enter Length in Kilometers: ");
        double length = sc.nextDouble();

        System.out.println(convert(length));*/

        System.out.print("Enter Number: ");
        double num = sc.nextDouble();

        System.out.println(CheckInt(num));

        sc.close();
    
    }
//2] Write a program to calculate CGPA using marks of three subjects(out of 100). 
      /*public static int CGPA(int marks){
        if (marks>=90) return 10;
        else if (marks>= 80) return 9;
        else if (marks>= 70) return 8;
        else if (marks>= 60) return 7;
        else if (marks >= 50) return 6;
        else if (marks >=40) return 5;
        else return 0;      

        }*/
//3] Write a program to ask user name and greet him.
        /*public static String Greet(String name){
            // System.out.println("Hello"+name+" have a Good Day");

            return "Hello "+name+" have a Good Day";
        } */

//4] Write a java program to convert kilometer to miles.

      /*public static double convert(double length){
            double m = length*0.621371;
            return m;
        
        } */
        
//5] write a java program to detect weather the entered number is integer or not.

        public static String CheckInt(double num){
            if (num == (int) num) {
                return "the Number is an Integer.";
            }else{
                return "The number is not Integer.";
            }


        }
}

