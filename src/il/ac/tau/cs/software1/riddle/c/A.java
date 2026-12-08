package il.ac.tau.cs.software1.riddle.c;

/**
 * Question 9: change only the signatures of the methods and the declarations of the fields.
 * Do not change the code inside the methods, the names of the methods, or the value of k.
 */
public class A {
	
	private int k = 1;
	// static, so that the static getSecond(int), getForth(int) and getThird() can read it
	private static int l;
	
	public A(int l) {
		this.l=l;
	}
	
	public int getK() {
		return k;
	}
	
	public int getL() {
		return l;
	}

	public static int getFirst() { // B calls it as A.getFirst()
		System.out.println("001");
		return 1;
	}
	
	private static int getFirst(int i) {
		System.out.println("002");
		return -10;
	}

	public static double getSecond() { // B calls it as A.getSecond()
		System.out.println("003");
		return 1;
	}
	
	public static int getSecond(int i) {
		System.out.println("004");
		return l+i;
	}

	public static int getThird() { // B calls it as A.getThird()
		System.out.println("005");
		return l;
	}

	public int getThird(int i) { // k is an int, so short cannot be returned
		System.out.println("006");
		return k;
	}
	
	public static int getForth() { // B calls it as a.getForth()
		System.out.println("007");
		return getForth(0);
	}
	
	public static int getForth(int i) {
		System.out.println("008");
		return l+i;
	}

}
