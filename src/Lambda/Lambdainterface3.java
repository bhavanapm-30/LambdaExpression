package Lambda;
interface Calculators{
	int multiply(int a, int b) ;
	
}
public class Lambdainterface3 {
	public static void main(String[] args) {
		Calculators c=(a,b)->a*b;
		System.out.println(c.multiply(10,20));
		System.out.println(c.multiply(10,6));
		
	}

}
