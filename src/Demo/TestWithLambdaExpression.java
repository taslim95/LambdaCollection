package Demo;

@FunctionalInterface
interface Car
{
	public void bookCab();
}


	public class TestWithLambdaExpression {
		public static void main(String[] args) {
			//create LAMBDA expression.
			Car cab= ()->System.out.println("Ola cab is booked......");
			cab.bookCab();

		}

	}
