import java.util.Scanner;

class User{
	int userId;
	String name;
	public User(int userId, String name) {
		this.userId = userId;
		this.name = name;
	}
	
	public void showUserDetails() {
		System.out.println("User Name: "+ name);
		System.out.println("User ID: "+ userId);
	}
}

class Customer extends User{
	String address;
	public Customer(int userId, String name, String address) {
		super(userId, name);
		this.address = address;
	}
	
	@Override
	public void showUserDetails() {
		System.out.println("User Name: "+ name);
		System.out.println("User ID: "+ userId);
		System.out.println("Address: "+ address);
	}
}

class PremiumCustomer extends Customer{
	double discount;
	public PremiumCustomer(int userId, String name, String address, double discount) {
		super(userId, name, address);
		this.discount = discount;
	}
	
	public double calculateBill(double amount) {
		if(amount <= 0) {
			System.out.println("Invaild Amount");
		}
		if(discount > 50) {
			System.out.println("Invaild discount");
		}
		return amount - (discount / 100) * amount;
	}
}

class DeliveryPartner extends User{
	String vehicleType;
	public DeliveryPartner(int userId, String name, String vehicleType) {
		super(userId, name);
		this.vehicleType = vehicleType;
	}
	
	public void deliveryOrder() {
		System.out.println("Order delivered using "+vehicleType);
	}
}

class Manager extends User{
	public Manager(int userId, String name) {
		super(userId, name);
	}
	
	public void monitorSystem() {
		System.out.println("Manager's has this Previllage");
	}
}

class Admin extends User{
	public Admin(int userId, String name) {
		super(userId, name);
	}
	
	public void addUser() {
		System.out.println("New User added successfully");
	}
}

public class FoodCourt {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter these Details: ");
		System.out.print("UserID: ");
		int userId = sc.nextInt();
		System.out.print("Name: ");
		String name = sc.next();
		System.out.print("Address: ");
		String address = sc.next();
		System.out.print("Discount: ");
		double discount = sc.nextDouble();
		
		Customer c = new Customer(userId, name, address);
		PremiumCustomer pc = new PremiumCustomer(userId, name, address, discount);
		DeliveryPartner dp = new DeliveryPartner(userId, name, "Bike");
		Admin admin = new Admin(userId, name);
		
		while(true) {
			System.out.println();
			System.out.println("*******************Food Court********************");
			System.out.println();
			System.out.println("            Menu            ");
			System.out.println("1. Show Customer Details");
			System.out.println("2. Calculate Bill");
			System.out.println("3. Deliver Order");
			System.out.println("4. Add user");
			System.out.println("5. Exit");
			System.out.println();
			System.out.println("Choose Option: ");
			
			int selectedOption = sc.nextInt();
			boolean isExit = false;
			
			switch(selectedOption) {
			case 1:
				pc.showUserDetails();
				break;
			case 2:
				System.out.print("Enter Bill amount: ");
				double amount = sc.nextDouble();
				
				double finalBill = pc.calculateBill(amount);
				System.out.println("Final Bill after Discount: "+ finalBill);
				break;
			case 3:
				dp.deliveryOrder();
				break;
			case 4:
				admin.addUser();
				break;
			case 5:
				isExit = true;
				break;
			default:
				System.out.println("Invalid Operation");
			}
			
			if(isExit) {
				break;
			}
		}
		
	}
}
