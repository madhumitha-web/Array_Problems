package module_3_array;
import java.util.PriorityQueue;


public interface JavaApplication10 {
	PriorityQueue<Double> pq2 = null;
	Object pq1 = null;

	public static void execution() {
		Object priorityQueue;
		PriorityQueue<Double> pql = new PriorityQueue<Double>();
		pql.add(11.11);pql.add(-22.22);pql.add(33.33);
		pql.add(-44.44);pql.add(55.55);pql.add(66.66);
		System.out.println(pql);
		
		PriorityQueue<Double>pq1  = new PriorityQueue<Double>();
		pq2.add(11.11);pq2.add(-22.22);pq2.add(33.33);
		pq2.add(-44.44);pq2.add(55.55);pq2.add(66.66);
		System.out.println(pq2);
		
		System.out.println(pql.equals(pq2));
		System.out.println(pq1.hashCode());
		System.out.println(pq2.hashCode());

	}
	
}
