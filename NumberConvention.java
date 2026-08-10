import java.util.Scanner;

class Converter{
    public String Number;
    public int outNum;
    public int InNumType;
    public int toSys;
     
    Scanner sc = new Scanner(System.in);

    public void takeUserInput(){
        System.out.print("Enter Number: ");
        Number = sc.nextLine();
    }
    void InNum(){
        System.out.println("Enter From which Number System you want to convert. Press following Number.");
        System.out.format("1] Decimal\n2] Binary\n3] octal\n4] Hexadecimal\n");
       
        System.out.print("Enter Your Choice: ");
        InNumType = Integer.parseInt(sc.nextLine());

        System.out.println("Enter Convert to which System.");
        System.out.format("1] Decimal\n2] Binary\n3] octal\n4] Hexadecimal\n");
        
        System.out.print("Enter Your Choice: ");
        toSys = Integer.parseInt(sc.nextLine());

        takeUserInput();

        try {
            int decNum;
                switch (InNumType) {
                case 1:
                    decNum = Integer.parseInt(Number);
                    break;
                case 2:
                    decNum = BinaryToDecimal();
                    break;
                case 3:
                    decNum = octalToDecimal();
                    break;
                case 4:
                    decNum = HexadecimalToDecimal();
                    break;
                default:
                    System.out.println("Invalid input.");
                    return;
            }

            Number = String.valueOf(decNum);
                     switch (toSys) {
                case 1:
                    if (InNumType == 1) {
                        System.out.println("Already in Decimal.");
                    } else {
                        System.out.println("Decimal: " + Number);
                    }
                    break;
                case 2:
                    if (InNumType == 2) {
                        System.out.println("Already in Binary.");
                    } else {
                        decimanToBinary();
                    }
                    break;
                case 3:
                    if (InNumType == 3) {
                        System.out.println("Already in Octal.");
                    } else {
                        decimanToOctal();
                    }
                    break;
                case 4:
                    if (InNumType == 4) {
                        System.out.println("Already in Hexadecimal.");
                    } else {
                        decimanToHexadecimal();
                    }
                    break;
                default:
                    System.out.println("Invalid target system.");
            }
         } catch (Exception e) {
            System.out.println("Invalid Input.");
        }  
    }
    void decimanToBinary(){
        int x = Integer.parseInt(Number);
        int a = 0;
        int n = x;
        int bin[] = new int[100];
        do{
            bin[a] = x%2;
            x = x/2;
            a++;
        }while(x != 0);

        System.out.print("BInary NUmber of "+n+" is: ");
        for(int j = a-1; j >= 0; j--){
            System.out.print(bin[j]);
        }
    }
    void decimanToOctal(){
        int x = Integer.parseInt(Number);
        int a = 0;
        int n = x;
        int arr[] = new int [100];
        do{
            arr[a] = x%8;
            x = x/8;
            a++;
        }while(x!=0);
        System.out.print("OCtal NUmber of "+ n + " is: ");
        for(int k = a-1; k>=0; k--){
            System.out.print(arr[k]);
        }
    }
    void decimanToHexadecimal(){
        int x = Integer.parseInt(Number);
        int n = x;
        int a = 0; 
        char []arr = new char[100];
        do{
            int r =x%16;
            if (r < 10){
                arr[a] = (char)('0'+ r);
            }else{
                arr[a] = (char)('A'+(r - 10));
            }
            x = x/16;
            a++;
        }while(x!=0);
        System.out.print("Hexadecimal Number of "+n+" is: ");
        for(int k = a-1; k>=0; k--){
            System.out.print(arr[k]);
        }
    }
    int BinaryToDecimal(){
        int x = Integer.parseInt(Number);
        int r;
        int  deciNum = 0;
        int power = 1;
        do{
            r = x%10;
            x = x/10;
            deciNum = deciNum + r * power;
            power = power * 2;
        }while(x!=0);
        return deciNum;
    }
    int octalToDecimal(){
        // int x = Integer.parseInt(Number,8);
        int x = Integer.parseInt(Number);
        int dec = 0;
        int power = 1;
        while (x!=0) {
            dec = dec + (x%10) * power;
            power = power * 2;
            x = x/10;
        }
        return dec;
    }
    int HexadecimalToDecimal(){
        int x = Integer.parseInt(Number,16);
        return x;
    }
}
public class NumberConvention {
    public static void main(String[] args) {
        Converter c = new Converter();
        c.InNum();
    }
}