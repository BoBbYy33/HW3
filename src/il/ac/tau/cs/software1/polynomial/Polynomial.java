package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// coefficients[i] is the coefficient of x^i. The array always holds at least one cell,
	// so the zero polynomial is an array with a single 0. Cells above the degree are allowed
	// to hold 0 (setCoefficient may leave such cells behind), which is why getDegree looks
	// for the highest cell that is not 0 instead of trusting the length of the array.
	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		coefficients = new double[1];
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		// A copy, so that the caller cannot change this polynomial through its own array
		this.coefficients = new double[coefficients.length];
		for (int i = 0; i < coefficients.length; i++) {
			this.coefficients[i] = coefficients[i];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		for (int n = coefficients.length - 1; n > 0; n--) {
			if (coefficients[n] != 0.0) {
				return n;
			}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n >= coefficients.length) {
			return 0.0;
		}
		return coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n >= coefficients.length) {
			// Grow the array so that cell n exists. The new cells hold 0, which is exactly
			// the coefficient that those powers had until now.
			double[] longer = new double[n + 1];
			for (int i = 0; i < coefficients.length; i++) {
				longer[i] = coefficients[i];
			}
			coefficients = longer;
		}
		coefficients[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int degree = Math.max(getDegree(), polynomial.getDegree());
		double[] sum = new double[degree + 1];
		for (int n = 0; n <= degree; n++) {
			sum[n] = getCoefficient(n) + polynomial.getCoefficient(n);
		}
		// The highest coefficients may cancel out; getDegree of the result takes care of that
		return new Polynomial(sum);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] multiplied = new double[coefficients.length];
		for (int n = 0; n < coefficients.length; n++) {
			multiplied[n] = coefficients[n] * a;
		}
		return new Polynomial(multiplied);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		// Horner's method: a0 + x*(a1 + x*(a2 + ...)), from the highest power downwards
		double value = 0.0;
		for (int n = getDegree(); n >= 0; n--) {
			value = value * x + coefficients[n];
		}
		return value;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		int degree = getDegree();
		if (degree == 0) {
			// The derivative of a constant is the zero polynomial
			return new Polynomial();
		}
		double[] derivative = new double[degree];
		for (int n = 1; n <= degree; n++) {
			derivative[n - 1] = n * coefficients[n];
		}
		return new Polynomial(derivative);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial first = getFirstDerivation();
		Polynomial second = first.getFirstDerivation();
		return first.computePolynomial(x) == 0.0 && second.computePolynomial(x) != 0.0;
	}
}
