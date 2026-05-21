package javahworkproject;
//instance we can call static method directly by using class name..
//In instance we can call directly instance method.. 

public class TestDemo2 {
	static void method1() {
		System.out.println("Method1 calling ");
		TestDemo2 t2=new TestDemo2();
		t2.method2();
	}
	void method2() {
		System.out.println("Method2 calling");
		method3();
		method4();
	}
	void method3() {
	 System.out.println("method3 calling"); 
	 method5();
	}
	void method4() {
		 System.out.println("method4 calling"); 
	}
	void method5() {
		 System.out.println("method5 calling"); 
	}
	public static void main(String[] args) {
		System.out.println("Main method calling");
		method1();
		//TestDemo t2=new TestDemo();
	}

}
