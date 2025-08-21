package module_3_array;

public interface JavaApplication8 {
public static void execution() {
	int[] array = new int[5];array[0]= 1;array[1]= 2;array[2]= 3;array[3]= 4;array[4]= 5;
	int firstElement = array[0];
	int lastElement = array[array.length - 1];
	if (array.length % 2 !=0) {
		int middleElement = array[array.length/2];
		System.out.println("first element:"+firstElement);
		System.out.println("middle element:"+middleElement);
		System.out.println("last element:"+lastElement);

	}

	else {
		System.out.println("first element:"+firstElement);
	System.out.println("array is of even lenght!so middle element does not exist");
	System.out.println("last element:"+lastElement);

}
}
}