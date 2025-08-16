package Demo;

//create a functional Interface
interface Cab01
{
	public void bookCab(String source, String destination);
}
class Olaaa implements Cab01
{
	public void bookCab(String source , String destination)
	{
		System.out.println("Ola cab is booked from " + source+ " To "+destination);
	}
}
public class Test {

	public static void main(String[] args)
	{
		Cab01 cab=new Olaaa();
		cab.bookCab("gomo", "dhanbad");
	}

}
