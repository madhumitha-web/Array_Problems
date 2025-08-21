package module_3_array;

import java.util.ArrayList;

public interface JavaApplication9 {
	public static void execution() {
		//create
		ArrayList<Integer>al=new ArrayList<Integer>();
		//insert
		al.add(1);al.add(-2);al.add(3);
		al.add(-4);al.add(5);al.add(-6);
		//read
		for(int i=0;i<al.size();i++){
			System.out.println(al.get(i));
		}
		//update
		al.set(3,40);
		//delete
		al.remove(2);
		}
	}


