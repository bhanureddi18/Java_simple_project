package javahworkproject;

public class Student {
	static String collegename;{
		collegename="Vignan";
				System.out.println(collegename);
	}
	String studentname;
	int rollno;
	float marks;
	void method(){
		System.out.println(studentname);
		System.out.println(rollno);
		System.out.println(marks);
	}

	public static void main(String[] args) {
		Student s=new Student();
		s.studentname="Bhanu";
		s.rollno=81;
		s.marks=7.81f;
		s.method();
		
		
		

	}

}
