package cursors.Enumeration;

import java.util.Enumeration;
import java.util.Vector;

public class EnumerationProgram {
	public static void main(String[] args) {
		Vector v = new Vector();
		System.out.println(v);

		for (int i = 1; i <= 10; i++) {
			v.add(i);
		}
		System.out.println(v);

		Enumeration e = v.elements();
		while (e.hasMoreElements()) {
			Object i = e.nextElement();
			System.out.println(i);
		}
	}
}