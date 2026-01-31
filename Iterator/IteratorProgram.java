package cursors.Iterator;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class IteratorProgram {
	public static void main(String[] args) {
		LinkedHashSet lhs = new LinkedHashSet();
		System.out.println(lhs);

		for (int i = 1; i <= 8; i++) {
			lhs.add(i);
		}
		System.out.println(lhs);

		Iterator i = lhs.iterator();
		while (i.hasNext()) {
			Integer x = (Integer) i.next();
			if (x % 2 == 0) {
				System.out.println(x);
			} else {
				i.remove();
			}
		}
		System.out.println(lhs);
	}
}