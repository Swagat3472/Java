package java_Oop_Task_11_12;

import java.util.Scanner;

public class Array_opre {
		public static void main(String[] args) {
			int arr[] = new int [5];
			Array_opre ao = new Array_opre();
			ao.acceptArrayEle(arr);
			ao.larNum2Ed(arr);
			ao.smallNum2Ed(arr);
		}
		public void acceptArrayEle(int arr[]) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Elements in array :");
			for(int i = 0; i<arr.length;i++) {
				arr[i]= sc.nextInt();
			}
		}
		public void larNum2Ed(int arr[]) {
			int temp = 0;
			for(int i =0 ;i<arr.length;i++) {
				for(int j =i+1; j<arr.length;j++) {
					if(arr[i]>arr[j]) {
						temp = arr[i];
						arr[i] = arr[j];
						arr[j]= temp;
					}
				}
			}
			System.out.println("The 2ed largest Element in array is :"+arr[arr.length-2]);
		}
		public void smallNum2Ed(int arr[]) {
			int temp = 0;
			for(int i =0 ;i<arr.length;i++) {
				for(int j =i+1; j<arr.length;j++) {
					if(arr[i]<arr[j]) {
						temp = arr[i];
						arr[i] = arr[j];
						arr[j]= temp;
					}
				}
			}
			System.out.println("The 2ed Smallest Element in array is :"+arr[arr.length-2]);
		}
		
}
