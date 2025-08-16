package Demo;
/*
 * Functional Imtrface with LAMBDA Expression
 * 	//using Return Statement & Return Value
 */
interface Car01
{
	public String bookCab002(String source, String destination);
	
}
/*
 * no need to write the Implemented Class
 */
/*class OLA001 implements Car01 {
	public String bookCab002(String source, String destination) {
		
	System.out.println("OLA cab is Booked from " + source +"to" +destination);
	//using Return Statement & Return Value
	return ("Price :500 Rs");
	}
} */
	public class Test001{
		public static void main(String[] args) {
			//write lambda Expression
			//we should avoid writting Name Of the Method,,access Specifier and Return Type
			// here we are using "->" for addressing Lambda Expression
			//here we have 2 statements so we need to use curly braces here after "->" Lambda Expression
			Car01 cab001=(String source, String destination)-> {
				System.out.println("OLA cab is Booked from " + source +" to " +destination);
				//using Return Statement & Return Value
				return ("Price :500 Rs");
			};// we need to give semicolon after using LAMBDA EXPRESSION
			System.out.println(cab001.bookCab002("HYD","Mumbai"));
		}
		
	}


