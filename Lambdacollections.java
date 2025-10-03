package lambda;

import java.util.ArrayList;

public class Lambdacollections {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> al=new ArrayList<Integer>();
		al.add(2);
		al.add(5);
		al.add(9);
		al.add(4);
		for(Integer ele:al)
		{
			System.out.println(ele);
		}
		
		//al.forEach(ele->System.out.println(ele));
	}

}
