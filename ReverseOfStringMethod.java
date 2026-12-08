package pack_one;

import java.util.Scanner;

public class ReverseOfStringMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Scanner obj=new Scanner(System.in);
		//System.out.println("enter any string");
		//String s=obj.nextLine();
		StringBuilder  sb1=new StringBuilder("noufiya");
		StringBuffer sb2=new StringBuffer("praveena");
		System.out.println(sb1);
		System.out.println(sb1.insert(7, "Sulfikar"));
		System.out.println(sb1.replace(7, 9, "Zul"));
		//System.out.println(sb1.reverse());
		//System.out.println(sb1.);
		System.out.println(sb1.delete(0, 4));
		
	//buffer
		
		System.out.println(sb2.insert(8, "Praveen"));
		System.out.println(sb2.replace(0, 3, "paru"));
		System.out.println(sb2.delete(12, 16));
		
	
		

	}

}
