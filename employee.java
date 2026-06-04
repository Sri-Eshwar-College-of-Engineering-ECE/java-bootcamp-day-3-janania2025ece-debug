import java.util.Scanner;

public class employee {
	String EmployeeName;
	static int count=0;
	static boolean EmployeeID=false;
static void database() {
	EmployeeID=true;
	if(EmployeeID && count<10) {
		count++;
		System.out.println("Total number of Employee created: "+count);
	}
	
}
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the Employee name");
		String EmployeeName=scanner.next();
		System.out.println("The EmployeeName is:"+EmployeeName);
		database();
	
	}

}
