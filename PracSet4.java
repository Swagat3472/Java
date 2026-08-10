import java.util.Scanner;
public class PracSet4 {
    public static void main(String[] agar){
       
        Scanner sc = new Scanner(System.in);

        // System.out.print("Enter marks of Maths: ");
        // int m1 = sc.nextInt();

        // System.out.print("Enter marks of Phy: ");
        // int m2 = sc.nextInt();

        // System.out.print("Enter marks of Chem: ");
        // int m3 = sc.nextInt();

        // System.out.println(IsPass(m1, m2, m3));

        // System.out.print("Enter Your Income: ");
        // float income = sc.nextFloat();
        // System.out.println(Tax(income));

        System.out.print("Enter Date in 1 to 7 to find Day: ");
        int date = sc.nextInt();

        System.out.println("Day is "+WeekDay(date));
        sc.close();


    }

// WJP to find weather student is pass or not and also pass indivisvaly in all 3 subjects.
    public static String IsPass(int m1,int m2,int m3){
        float a = (m1+m2+m3)/3.0f;
        if(a>=40 && m1>=35 && m2>= 35 &&m3>= 35){
            return("Congratulation your are Pass.");
        }else{return "You are Fail.";}
    }

// Calculate income Tax paid by an Employee to the goverment as per the slabs mentiond below
        // 2.5-5L -> 5%;
        // 5.0-10.0L -> 20%;
        // Above 10.0L -> 30%;

    public static String Tax(float  income){
        float tax = 0;
        if(income<250000){
            return ("No tax should payable below 2.5L");
        }else if(income > 250000 && income < 500000){
            tax = tax + 0.05f * (income - 250000);
            return ("The ₹"+tax+" is payable as a Tax on your Income."); 
        }else if(income >= 500000 && income < 1000000){
           tax = tax + 0.05f * (500000 - 250000);
           tax = tax + 0.20f * (income - 500000);

            return ("₹"+tax+ "is payable as a Tax on your Income.");
        }else{
            tax = tax + 0.05f * (500000 - 250000);
           tax = tax + 0.20f * (1000000 - 500000);
           tax = tax + 0.30f * (income - 1000000);
            return ("₹"+tax+" is payable as a Tax on your Income.");
        }

    }


    public static String WeekDay(int date){
        switch (date){

            case 1:
             return ("Monday");
            case 2: 
             return ("Tuesday");
            case 3:
             return ("Wednesday");
            case 4: 
             return ("Thusday");
            case 5:
             return ("Friday");
            case 6:
             return ("Satuday");
            case 7:
             return ("Sunday");
            default:
            return "Invalid Input";
        }

    }
}
