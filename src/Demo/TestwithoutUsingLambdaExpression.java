package Demo;

@FunctionalInterface //functional Interface
interface Cab //parent interface for Ola Class
{
	public void bookCab();//single abstract Method
}
 class Ola implements Cab
 {
	 public void bookCab() {
		 System.out.println("Ola Cab is Booked.......");
		 
	 }
 }


public class TestwithoutUsingLambdaExpression {

	public static void main(String[] args) {
		// creating Object Of OLa class In the main Method
		Cab cab=new Ola();
		cab.bookCab();

	}

}
