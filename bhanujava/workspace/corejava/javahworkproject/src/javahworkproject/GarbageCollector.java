package javahworkproject;

public class GarbageCollector {
	String name;
	String college_name;
	int roll_no;
	GarbageCollector i;//isloation..-*
	void method() {//method inside object..
		GarbageCollector gc=new GarbageCollector();	
		System.out.println("vcube");
	}

	@Override
	protected void finalize() throws Throwable {

		System.out.println("Object destroy");
	}

	void detils() {
		System.out.println(name);
		System.out.println(college_name);
		System.out.println(roll_no);
	}

	public static void main(String[] args) {
//		System.out.println();
		GarbageCollector g = new GarbageCollector();
		g.name = "Bhanu";
		g.college_name = "vignan";
		g.roll_no = 81;
		g.detils();
		// nullify
		g = null;
//		System.gc();
//		g.detils();when we our method called....
//Exception in thread "main" java.lang.NullPointerException: Cannot invoke "javahworkproject.GarbageCollector.detils()" because "g" is null
//	at javahworkproject.GarbageCollector.main(GarbageCollector.java:29)
		// Re assignment..
		GarbageCollector g1 = new GarbageCollector();
		GarbageCollector g2 = new GarbageCollector();
		GarbageCollector g3 = new GarbageCollector();
		g1 = g2;
		g3 = g2;
		g3 = g1;

		System.out.println(g1);
		System.out.println(g2);
		System.out.println(g3);
//		System.gc();
		// Anonymous object...
		new GarbageCollector().method();
		System.out.println(new GarbageCollector());
		//System.gc();
		// island of isolation....
		GarbageCollector g4 = new GarbageCollector();
		GarbageCollector g5 = new GarbageCollector();
		GarbageCollector g6 = new GarbageCollector();
		g4.i = g5;
		g6 .i= g4;
		g5.i = g6;
		g4 = null;
		g5 = null;
		//g6 = null;
		System.out.println(g4);//method inside object...
		// System.out.println();
		g6.method();
		System.gc();
		//method inside object...
		

	}

}
