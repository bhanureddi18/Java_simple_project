package javahworkproject;

public class TestDemo4 {
	static void bhanu() {
		System.out.println("Bhanu prasad");
		//bhanu();
	}
	static void bhanu2() {
		System.out.println("bhanu reddi");
		//bhanu2();
	}
	void bhanu3() {
		System.out.println("R.bhanu");
		bhanu4();
	}
	void bhanu4() {
		System.out.println("Bhanu prasad reddi");
		
		
	}

	public static void main(String[] args) {
		System.out.println("Mr.Bhanu prasad reddi");
		TestDemo4 t4=new TestDemo4();
		t4.bhanu3();
		bhanu2();
		bhanu();
		
		
		
		

	}

}
