package cursors.ListIterator;

import java.util.LinkedList;
import java.util.ListIterator;

public class ListIteratorProgramCase1 {
	public static void main(String[] args) {
		LinkedList<String> li = new LinkedList<>();
		li.add("Yash");
		li.add("Puneeth");
		li.add("Sudeep");
		li.add("srimuruali");
		li.add("Rakshith");
		li.add("Rishabh");
		System.out.println("Before Removing: " + li);

		System.out.println("**removal of an element using remove() of ListIterator**");

		ListIterator listItr = li.listIterator();
		while (listItr.hasNext()) {
			String name = (String) listItr.next();
			if (name.equals("Rakshith"))
				listItr.remove();
		}
		System.out.println("After Removing: " + li);
	}
}