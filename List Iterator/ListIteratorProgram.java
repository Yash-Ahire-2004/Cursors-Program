package cursors.ListIterator;

import java.util.LinkedList;
import java.util.ListIterator;

public class ListIteratorProgram {
	public static void main(String[] args) {
		LinkedList<String> li = new LinkedList<>();
		li.add("Yash");
		li.add("Puneeth");
		li.add("Sudeep");
		li.add("srimuruali");
		li.add("Rakshith");
		li.add("Rishabh");
		System.out.println(li);

		System.out.println("-------------------------");
		System.out.println("**accessing elements in forward direction**");
		ListIterator listItr = li.listIterator();
		while (listItr.hasNext()) {
			System.out.println(listItr.next());
		}

		System.out.println("-------------------------");
		System.out.println("**accessing elements in backward direction**");
		while (listItr.hasPrevious()) {
			System.out.println(listItr.previous());
		}
	}
}