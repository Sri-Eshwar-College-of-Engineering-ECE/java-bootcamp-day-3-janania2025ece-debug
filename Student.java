import java.util.Scanner;

public class Student {
	 String Name="Ram";
	 int rollNo=101;
	
		void display() {
		System.out.println("The name of the Student:"+Name);
		System.out.println("The Rollno of the student:"+rollNo);
		
	}
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the Student Name");
		String StudentName=scanner.next();
		Student student1=new Student();
		System.out.println("Enter the Student Roll_NO");
		int StudentrollNo=scanner.nextInt();
		Student student=new Student();
		System.out.println("The name of the Student:"+StudentName);
		System.out.println("The Rollno of the student:"+StudentrollNo);
		student1.display();
		
		
		

	}

}
