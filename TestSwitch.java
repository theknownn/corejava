import java.util.Scanner;

public class TestSwitch{
	public static void main(String[] args){
		 
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Value of a & b");
		int a = sc.nextInt();
		char ch = sc.next().charAt(0);
 		int b= sc.nextInt();
		switch(ch){
			case  '+':
					System.out.println(a+" "+ch+" "+b+" = " +(a+b));
					 break;
			case  '-' :
					System.out.println(a+" "+ch+"  "+b+" = " +(a-b));
					break;
			case '*':
					System.out.println(a + "  " + ch + "  " + b + " = " +(a*b));
					break;
			case '/' : 
					System.out.println(a + "  " + ch + "  " + b + " = " + (a/b));

					break;

			case '=':
					System.out.println(a+""+ch+""+b+"="+(a=b));
					break;
			default:
					System.out.println("Invalid");
			}
	}




}




