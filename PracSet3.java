public class PracSet3 {
    public static void main(String[] agar){
        //Write a code to convert string to lower case.
        String a = "Swagat Patil";
        a = a.toLowerCase();
        System.out.println(a);

        a = a.toUpperCase();
        System.out.println(a);

        // write a program to replace whiteSpace with Underscore.
        String text = "The Biology is Science Subject";
        System.out.println(text.replace( " ", "_"));

        String g = text.replace("Biology","Physics");
        System.out.println(g);

        String DT = "Heyy How are you  doing in this summer   .";

        System.out.println(DT.indexOf("  "));
        System.out.println(DT.indexOf("   "));

        String b = "\"Dear Harry, This Java Course is nice.\"";
        System.out.println(b);
        


    }   
}
