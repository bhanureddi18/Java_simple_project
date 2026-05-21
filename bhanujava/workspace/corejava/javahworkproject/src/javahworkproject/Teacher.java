package javahworkproject;

public class Teacher {
	//String branch;
//	branch="AI&DS";
//		System.out.println(branch);

	String subject;
	int period;
	String time;
	static String branch;
	{
		branch="AI&DS";
		//System.out.println(branch);
	}
	void collage() {
		System.out.println(subject);
		System.out.println(period);
		System.out.println(time);
		System.out.println(branch);
	}

	public static void main(String[] args) {
		Teacher t = new Teacher();
		t.subject = "Data learning";
		t.period = 01;
		t.time = "8:00-9:00";
		//t.branch = "AI&DS";
		t.collage();
		// ***********************************************
		t.subject = "Machine learning";
		t.period = 02;
		t.time = "9:10-10:00";
		//t.branch = "AI&DS";
		t.collage();
		// ************************************************
		t.subject = "Operating system";
		t.period = 03;
		t.time = "10:30-11:20";
		//t.branch = "AI&DS";
		t.collage();
		// ***************************************************
		t.subject = "M.s";
		t.period = 04;
		t.time = "11:20-12:20";
		//t.branch = "AI&DS";
		t.collage();

	}

}
