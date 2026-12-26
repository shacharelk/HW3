package il.ac.tau.cs.software1.polynomial;
import java.util.Arrays;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients;

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coefficients = new double[] {0.0};
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
    		this.coefficients = coefficients.clone();
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		int numberOfCoeffocients = this.coefficients.length;
		for (int i = numberOfCoeffocients - 1; i >= 0; i-- ){
			if (this.coefficients[i] != 0.0){
				return i;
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
		if (n <= this.coefficients.length - 1){
			return coefficients[n];
		}
		return 0.0;
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n <= this.coefficients.length -1){
			this.coefficients[n] = c;
		}
		else if(c != 0){	
			double[] newCoefficients = Arrays.copyOf(this.coefficients, n + 1);
			newCoefficients[n] = c;
			this.coefficients = newCoefficients;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int newDegree = Math.max(getDegree(), polynomial.getDegree());
		double[] polynomialSum = new double[newDegree + 1];
		for(int i = 0; i <= newDegree; i++){
			polynomialSum[i] = getCoefficient(i) + polynomial.getCoefficient(i);
		}
		Polynomial sum = new Polynomial(polynomialSum);
		return sum;
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */	
	public Polynomial multiply(double a) {
		int degree = getDegree();
		double[] polynomialMltiplied = new double[degree + 1];
		for(int i = 0; i <= degree; i++){
			polynomialMltiplied[i] = a * getCoefficient(i);
		}
		Polynomial multiplied = new Polynomial(polynomialMltiplied);		
		return multiplied;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double result = 0;
		for(int i = 0; i <= getDegree(); i++){
			result = result + Math.pow(x, i) * getCoefficient(i);
		}
		return result;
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
		if(degree == 0){
			return new Polynomial();
		}
		double[] polynomialDerivation = new double[degree]; 
		for(int i = 1; i <= degree; i++){
			polynomialDerivation[i - 1] = getCoefficient(i)*i;
		}
		Polynomial derivation = new Polynomial(polynomialDerivation);
		return derivation;
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDerivation = getFirstDerivation();
		Polynomial secondDerivation = firstDerivation.getFirstDerivation();
		if(firstDerivation.computePolynomial(x) == 0 && secondDerivation.computePolynomial(x) != 0){
			return true;
		}
		return false;
	}
}
