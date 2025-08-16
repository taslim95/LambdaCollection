package Predicates;
/*
 * we use Predicate Interfaces whenever we have Conditional Checks in the Program.
 * predicate --> one Parameter returns Boolean
 * Uses only if you have Conditional checks in your Program. */
import java.util.function.Predicate;

public class Demo {

	public static void main(String[] args) {
		//Example 1 
		Predicate<Integer> p=i ->(i>10);//p is the refrence variable here for String Type
		System.out.println(p.test(20));//true
		System.out.println(p.test(05));//false
		//Example 2: check the length of given string is greater than 4 or not.
		Predicate<String> pr=s->(s.length()>4);//pr is the refrence variable here for String Type
		System.out.println(pr.test("welcome"));//true
		System.out.println( pr.test("less"));//false
		//Example 3:Print array elements whose size is > 4 from array.
		String names[]= {"David","Scott","Smith","John","Mary"};
		//using Enhanced For Loop
		for (String name:names)
		{
		if(pr.test(name))
			{
				System.out.println(name);
			}/*
			 if (name.length()>4)//we can apply multiple condition heree by using Lambda Ex.
			{
				System.out.println(name);
			}*/
		}

	}

}
