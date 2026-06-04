import java.util.Scanner;
public class Bank {
	static String Bankname="StateBank";
	public static
	 int balance=1000;
	static void display(int Accountnumber) {
		
		System.out.println("Accountnumber: "+Accountnumber);
		System.out.println("Balance: "+balance);
		System.out.println("Bankname: "+Bankname);

}

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Accountnumber");
		 int Accountnumber=scanner.nextInt();
		Bank bank=new Bank();
		display(Accountnumber);
		}

}
