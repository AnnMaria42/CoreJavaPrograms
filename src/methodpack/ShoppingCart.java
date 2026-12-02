package methodpack;

import java.util.Scanner;

class ItemDetails{
	String item;
	int quantity;
	double price;
	
	public ItemDetails(String item, int quantity, double price) {
		this.item = item;
		this.quantity = quantity;
		this.price = price;
	}
	double totalPrice() {
		return quantity*price;
	}
	double discount(double total){
		double res = total*5/100;
		return res;
	}
	
}

public class ShoppingCart {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char ch;
		double total =0.0;
		double discountA = 0.0;
		do {
			String item;
			System.out.println("Enter the item: ");
			item = sc.next();
			System.out.println("Quantity: ");
			int quantity = sc.nextInt();
			System.out.println("Price: ");
			double price = sc.nextDouble();
			
			ItemDetails id = new ItemDetails(item,quantity,price);
			total += id.totalPrice();
			System.out.println("TOTAL PRICE : "+total);
			
			if(total>=2000) {
				discountA = id.discount(total);
				System.out.println("Discount amount: "+discountA);
			}
			total-=discountA;
			System.out.println("AMOUNT TO BE PAID: "+total);
			System.out.println("Do you want to continue shopping:(y/n)");
			ch = sc.next().charAt(0);
			
		}while(ch=='y'||ch=='Y');
		sc.close();
	}

}
