package Demo;
/*
 * Using LAMBDA EXPRESSION
 */
interface Cab001// functional Interface
{
	public void bookCab(String source, String destination);
}

public class TestUsingLAMBDAExpression {
	

		public static void main(String[] args)
		{
			//using LAMBDA Expression here..
			//here we are using 2 arguments 
			//we can also remove the data type of argument
			Cab001 cab01=( source, destination)-> System.out.println("Ola cab is booked from " + source+ " To "+destination);
		cab01.bookCab("Bangaluru", "Dhanbad");
		}
}
