import java.util.*;
public class products {
	static int totalproducts=1;
	void display() {
					totalproducts++;
			System.out.println("The Totalproducts are: "+totalproducts);
		
	}

	public static void main(String[] args) {
		
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter productid");
		int productid=scanner.nextInt();
		System.out.println("Enter the product name");
		String productname=scanner.next();
		products products=new products();
		System.out.println("Productid is: "+productid);
		System.out.println("Prosuctname is: "+productname);
		products.display();
	}

}
