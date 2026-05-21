package javahworkproject;

public class TestDemo {
//	static {
//		TestDemo t=new TestDemo();
//	}
	 void hello(){
		 System.out.println("Hello guys "); 
		//t.hello();(we cannot call because the object is created in main method)
	 }
	public static void main(String[] args) {
		System.out.println("Main method started");
		welcom();//static method  calling...
	//TestDemo t=new TestDemo();
		//t.hello();//instance method calling..
		System.out.println("Main method ended");
	}
	public static void welcom() {
		System.out.println("welcom to java world");
		TestDemo t=new TestDemo();
		t.hello();//(we cannot call because the object is created in main method)
					//(but in case object is created in static method,instance method is called)
	}

}
