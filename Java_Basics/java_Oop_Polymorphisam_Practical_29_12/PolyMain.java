package java_Oop_Polymorphisam_Practical_29_12;

import java.util.Scanner;

public class PolyMain {
			public static void main(String[] args) {
				
				Scanner sc = new Scanner(System.in);
				
//				Employee ep = new Employee();
//				System.out.println("Enter");
//				ep.acceptData(sc);
//				System.out.println(ep.toString());
				/*
				DiningTable dt = new DiningTable();
				dt.acceptData(sc);
				System.out.println(dt.toString());
				System.out.println();
				*/
				/*
				StudyTable st = new StudyTable();
				st.acceptData(sc);
				System.out.println(st.toString());
				System.out.println();
				*/
				/*
				ConferenceTable ct = new ConferenceTable();
				ct.acceptData(sc);
				System.out.println(ct.toString());
				System.out.println();
				*/
				
				OfficeTable ot = new OfficeTable();
				ot.acceptData(sc);
				System.out.println(ot.toString());
			
			}
}
