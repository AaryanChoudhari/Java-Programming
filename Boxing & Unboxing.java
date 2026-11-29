package string;
import java.util.Scanner;
public class string {

	public static void main(String[] args) {

		    Scanner sc=new Scanner(System.in);
		    String str1;
		    String str2;
		    String result;
		    System.out.println("Enter the 1st word:");
		    str1=sc.next();
		    System.out.println("Enter the 2nd word:");
		    str2=sc.next();
		    result=str1+" "+str2;
		    System.out.println("Concatination Operations:"+result);
		    System.out.println("Uppercase Operation:"+result.toUpperCase());
		    System.out.println("Lowercase Operation:"+result.toLowerCase());
		    System.out.println("Character at Operation:"+result.charAt(6));
		    System.out.println("Length Operation:"+result.length());
		    char boxobject='z';
		    System.out.println(boxobject);
		    char obj='x';
		    System.out.println(obj);

		  }
		}
