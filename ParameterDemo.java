package lambda;

public class ParameterDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cube c=(a)->{return (a*a*a);};
		System.out.println("cube of a number is "+c.calculate(4));

	}

}
