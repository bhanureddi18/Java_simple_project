package javahworkproject;

public class Objectcount { 
    static int count=0;
	
     {
    count++;
    System.out.println(count);
     }

	public static void main(String[] args) {
		Objectcount b=new Objectcount();
		Objectcount b1=new Objectcount();
		Objectcount b2=new Objectcount();
		Objectcount b3=new Objectcount();
		
		//System.out.println(count);
		

	}

}
