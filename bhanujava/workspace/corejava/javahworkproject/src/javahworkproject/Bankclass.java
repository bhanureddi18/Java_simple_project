package javahworkproject;

public class Bankclass {
	static int serial=0;
	static int accno=1235760;
	{
		
		serial++;
		accno++; 
		 System.out.println("serial no:"+ serial);
		 System.out.println("acc no:"+ accno);
		
	}
	String name;
	float balance;
	long mobile;
	 void display() {
		 
		 System.out.println("serial no:"+serial);
		 System.out.println("acc no:"+accno);
		 System.out.println("name:"+name);
		 System.out.println("balance:"+balance);
		 System.out.println("mobile:"+mobile);
		 System.out.println("\n");
		 
	
	 }
	public static void main(String[] args) {
		
		Bankclass b=new Bankclass();
		b.name="bhanu";
		//b.balance=500;
		b.mobile=9515135239l;
		b.display();
		
		b.name="prasad";
		//b.balance=500;
		b.mobile=9515135239l;
		b.display();
		
		b.name="reddi";
		b.mobile=9515135239l;
		b.display();
		

	}

}
