package Lambda;
//@FuntionalInterface
interface Messagee{
	void show();
}
public class FunInter {
	public static void main(String[] args) {
		Messagee m=new Messagee() {
			public void show() {
				System.out.println("I am Bhavana");
			}
		};
		m.show();
	}

}
