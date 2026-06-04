
public class Car {
static  String company="ABC Motors";
public
String Brand1="BMW";
int price1=15000;
String Brand2="TOYOTA";
int price2=18000;
String Brand3="HONDA";
int price3=20000;
void display() {
	System.out.println("Brand1: "+Brand1);
	System.out.println("Price1: "+price1);
	System.out.println("Company: "+company);
	System.out.println("Brand2: "+Brand2);
	System.out.println("Price2: "+price2);
	System.out.println("Company: "+company);
	System.out.println("Brand3: "+Brand3);
	System.out.println("Price3: "+price3);
	System.out.println("Company: "+company);
}

	public static void main(String[] args) {
		Car car =new Car();
		car.display();
	}

}
