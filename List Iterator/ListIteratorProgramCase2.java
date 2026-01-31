package cursors.ListIterator;

import java.util.LinkedList;
import java.util.ListIterator;

public class ListIteratorProgramCase2 {
	public static void main(String[] args) {
		LinkedList<String> li = new LinkedList<>();
		li.add("Yash");
		li.add("Puneeth");
		li.add("Sudeep");
		li.add("srimuruali");
		li.add("Rakshith");
		li.add("Rishabh");
		System.out.println("Before Replacing: " + li);

		System.out.println("**replace an element using set() of ListIterator**");
		
		ListIterator listItr = li.listIterator();
		while (listItr.hasNext()) {
			String name = (String) listItr.next();
			if (name.equals("srimuruali"))
				listItr.set("Allu Arjun");
		}
		System.out.println("After Replacing: " + li);
	}
}