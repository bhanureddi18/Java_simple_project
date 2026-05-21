package javahworkproject;

public class Bank2 {
	 static int serialno=0;
	 static int accno=1235761;//Because it will auto increment by one automatically for account number printing
//	in static → common/shared for all objects
//	instance variable → separate copy for each object ex : 1235761 , for user 2 also 1235760 , for 3 also 1235760
	String name;
	int balance;
	int mobileno;
	//instance block
	{
		serialno+=1;//auto increment when object is created
		accno+=1;
	}
	void display() {
		System.out.println("accno:" + accno);
		System.out.println(name);
		System.out.println("serialno:" + serialno);
		System.out.println(balance);
		System.out.println(mobileno);
		System.out.println("\n");
	}
	public static void main(String[] args) {
		Bank2 t=new Bank2();
		//when we created an object it loads whole instance and static data
		//then it accessing reffernce variable
		t.name="bhanu";
		t.mobileno=999004433;
		t.display();
		//method 2 calling...
		t.name="prasad";
		t.mobileno=999004433;
		t.display();
		//method3 calling
		t.name="reddi";
		t.mobileno=999004433;
		t.display();
		
		
		
	}

}
