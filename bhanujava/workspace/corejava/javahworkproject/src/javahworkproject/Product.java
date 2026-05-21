package javahworkproject;

public class Product {

	 String storename;
	{
		storename = "D_mart";
		System.out.println(storename);
	}
	int product_id;
	String product_name;
	float product_price;

	void details() {
		//System.out.println(storename);
		System.out.println(product_id);
		System.out.println(product_name);
		System.out.println(product_price);

	}

	public static void main(String[] args) {
		Product p = new Product();
		p.product_id = 1;
		p.product_name = "bottle";
		p.product_price = 250;
		// storename="D_mart";
		p.details();
		
		Product p1 = new Product();
		p1.product_id = 2;
		p1.product_name = "otts";
		p1.product_price = 350;
		// storename="D_mart";
		p1.details();
		

		Product p2 = new Product();
		p2.product_id = 3;
		p2.product_name = "Milk";
		p2.product_price = 35.0f;
		// storename="D_mart";
		p2.details();

	}
}
