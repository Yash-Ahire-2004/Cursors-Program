package cursors.ListIterator;

import java.util.LinkedList;
import java.util.ListIterator;

public class ListIteratorProgramCase3 {
	public static void main(String[] args) {
		LinkedList<String> li = new LinkedList<>();
		li.add("Yash");
		li.add("Puneeth");
		li.add("Sudeep");
		li.add("srimuruali");
		li.add("Rakshith");
		li.add("Rishabh");
		System.out.println("Before Adding: " + li);

		System.out.println("**add an element using add() of ListIterator**");

		ListIterator listItr = li.listIterator();
		while (listItr.hasNext()) {
			String name = (String) listItr.next();
			if (name.equals("Rakshith"))
				listItr.add("Rashmika");
		}
		System.out.println("After Adding: " + li);
	}
}