package Lambda;
interface Messagess{
	void display();
}
public class Functionalinterfacelambda {
		public static void main(String[] args) {
			Messagess m=()->{
				System.out.println("Hello I am Bhavana");
			};
			m.display();
}

}
