package javahworkproject;

public class TestDemo3 {
		//static {
		//TestDemo3 t1 = new TestDemo3();
		//t1.method2();
		//t1.method3();
		//}

		static void method1() {
			System.out.println("method1 calling");
			TestDemo2 t1 = new TestDemo2();
			//t1.method3();
			t1.method2();
			//method1();

		}
		void method2() {
			System.out.println("method2 calling");
			method1();
			method3();
		}
		void method3 (){
			System.out.println("method3 calling");
			//t1.method2();(error)
			//method2();
		}

		public static void main(String[] args) {
			System.out.println("main method started");

		}
	

	}


