package Lambda;
import java.util.function.Consumer;
public class Consumerfun2 {
		public static void main(String[] args) {
			Consumer<String> s=name->System.out.println("Student name: "+name);
			s.accept("Bhavana");
			Consumer<Integer> n=marks->System.out.println("Student marks: "+marks);
			n.accept(95);
		}

}
