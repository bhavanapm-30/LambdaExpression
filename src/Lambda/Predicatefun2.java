package Lambda;
import java.util.function.Predicate;
public class Predicatefun2 {
	public static void main(String[] args) {
		Predicate<Integer> result=marks ->marks>40;
		System.out.println("Student 1"+result.test(40));
		System.out.println("Student 2"+result.test(96));
		
	}

}
