package Lambda;
interface Message{
	void display(String name);
}
public class Lambdainterface {
	public static void main(String[] args) {
		Message m=name->{
			System.out.println("Welcome to "+name);
		};
		m.display("Java");
	}

}
