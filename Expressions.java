import java.util.*;
class Expressions
{
	public static void main(String[] args)
	{
		float base,height, area;
		System.out.println("Enter base & height");
		Scanner sc=new Scanner(System.in);
		base=sc.nextFloat();
		height=sc.nextFloat();
		area = base*height/0.5F;

		System.out.println("Area of a triangle is"+ area);
		
}
}