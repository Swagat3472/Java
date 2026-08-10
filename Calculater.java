import java.util.Scanner;
class InnerCalculater {
    Scanner sc = new Scanner(System.in);

    double Add(double num1, double num2 ){
        return num1 + num2;
    }
    double Sub(double num1,double num2){
        return num1 - num2;
    }
    double Multi(double num1 , double num2){
        return num1 * num2;
    }
    double Div(double num1 ,double num2){
        return num1 / num2;
    }
    void calculate(){
        System.out.print("Enter first Number: ");
        double result = sc.nextDouble();

        while (true) {

            System.out.print("Enter operator (+, -, *, /) or = to get Answer: ");
            char operator = sc.next().charAt(0);

            if (operator == '='){break;}

            System.out.print("Enter Next Number: ");
            double nextnum = sc.nextDouble();

            switch (operator) {
                case '+':
                    result = Add(result,nextnum);
                    break;
                case '-':
                    result = Sub(result, nextnum);
                    break;
                case '*':
                    result = Multi(result, nextnum);
                    break;
                case '/':
                    if(nextnum == 0){
                        System.out.println("Can not divide by '0'.");
                    }else{
                    result = Div(result, nextnum);}
                    break;
                default:
                    System.out.println("Enter Valid Opretor.");
                    break;
            }
            System.out.println("Current Result is: "+result);
        }
        System.out.println("Final result: "+result);
    }
    
}public class Calculater {
    public static void main(String[] args) {
        InnerCalculater i = new InnerCalculater();
        i.calculate();
    }
}
