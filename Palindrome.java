package pack_one;
import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner obj=new Scanner(System.in);
		System.out.println("Enter any String");
		String l=obj.nextLine();
		String r="";
		
		for(int i=l.length()-1;i>=0;i--)
		{
			r=r+(l.charAt(i));
		}
		if(l.equals(r.trim()))
		{
			System.out.println("The given string is palindrome");
		}
		else
		{
			System.out.println("Not palindrome");
		}

		

				
				
		

	}

}
