package TestProject;

import java.util.ArrayList;

public class StreamsArraylist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> arrl = new ArrayList<String>();

		arrl.add("mandar");
		arrl.add("urmila");
		arrl.add("vihaan");
		arrl.add("aabha");
		arrl.add("maddy");
		
		long c = arrl.stream().filter(s->s.startsWith("m")).count();
		
		System.out.print(c);
		
		
		
		
		
		
		
		
		
		
	}

}
