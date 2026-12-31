package java_Oop_Polymorphisam_Practical_29_12;

import java.util.Scanner;

public class ConferenceTable extends Table {
			private String topic;

			public ConferenceTable() {
				super();
				// TODO Auto-generated constructor stub
			}

			public ConferenceTable(String type, double price) {
				super(type, price);
				// TODO Auto-generated constructor stub
			}

			public ConferenceTable(String topic) {
				super();
				this.topic = topic;
			}

			public String getTopic() {
				return topic;
			}

			public void setTopic(String topic) {
				this.topic = topic;
			}
			
			public void acceptData(Scanner sc) {
				super.acceptData(sc);
				System.out.println("Enter Which Topic we have today to discuss : ");
				this.setTopic(sc.next());
			}

			@Override
			public String toString() {
				return super.toString()+"ConferenceTable [topic=" + topic + "]";
			}
			
}
