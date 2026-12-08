package il.ac.tau.cs.software1.riddle.b;

/**
 * Question 8: complete the code of printA, printA2 and printA3,
 * without changing B and C.
 */
public class A {

	private B b;

	public A(B b) {
		this.b = b;
	}

	public static void printA(B b) {
		// This constructor calls b.methodC, which prints b's s1
		new B(b, "");
	}

	public void printA2() {
		// foo calls methodD on its argument, which prints that B's s2
		B.foo(b);
	}

	public static void printA3(A a) {
		// methodB prints the s3 of the B it is called on. A reaches the private field b of
		// another A, because they are instances of the same class.
		a.b.methodB(a.b);
	}
	
}
