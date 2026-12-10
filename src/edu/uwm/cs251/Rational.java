package edu.uwm.cs251;

/**
 * An immutable class representing rational numbers.
 * It can only represent rationals in which both the 
 * numerator and denominator are 32 bit integers, 
 * and the denominator positive.
 */
public final class Rational implements Comparable<Rational> {

	private final int den, num;
	// Data Structure invariant:
	// den must be positive and if num is zero, must be 1.
	// If num is not zero than the gcd of the two
	// must be one.

	/**
	 * Create the rational number n/1.
	 * @param n integer value
	 */
	public Rational(int n) {
		num = n;
		den = 1;
	}

	/**
	 * Return the (positive) greatest common divisor
	 * of two non-negative integers.
	 * 
	 * If one (or both) are 0, return the largest of the absolute
	 * values of the two numbers.
	 * 
	 * In other words, return the largest positive number n
	 * such that n divides both a and b.  
	 * For example the GCD of -12 and 18 is 6.
	 * As a special case: the gcd of Long.MIN_VALUE and itself, is itself.
	 * @param a first number
	 * @param b second number
	 * @return GCD of the two arguments
	 */
	public static long gcd(long a, long b) {
		//Handle zero cases
		if (a == 0 && b != 0) return Math.abs(b);
		if (b == 0 && a != 0) return Math.abs(a);
		//Handle Equal case
		if (a == b) return Math.abs(a);
		//Handle Long.MIN_VALUE
		//if (a == Long.MIN_VALUE || b == Long.MIN_VALUE) return Long.MIN_VALUE;
		
		//Begin actual logic
			//Variable declarations
		long q1 = b;
		long q2 = a;
		long rem;
			//do while remainder is not zero
		do {
			//Divide Q1 (Initially b) by Q2 (Initially a)
				//Get the remainder
			rem = q1%q2;
				//Update q2
			if (rem != 0) {
				q1 = q2;
				q2 = rem;
			}
		//Continue the loop while the remainder isn't zero or the GCD isn't 0
		} while(rem != 0);
		//When the program reaches here, return gcd
		return Math.abs(q2);
	}

	/**
	 * Create the representation of m/n as a rational number.
	 * @param m numerator
	 * @param n denominator, must not be zero
	 * @exception ArithmeticException if m/n cannot be represented as a ration of two ints,
	 * where the denominator is positive.  For example, if n is zero, or if m is 1, and
	 * n is Integer.MIN_VALUE.
	 * 
	 */
	public Rational(int m, int n) {
		this((long)m, (long)n); // let the private constructor handle all the work.
	}

	// Internal constructor so that intermediate computatiosn can get bigger than
	// the size of an int.
	private Rational (long m, long n) {
		//If n is zero or negative, throw an exception
		if (n == 0) throw new ArithmeticException();
		if (n < 0) {
			n *= -1;
			m *= -1;
		}
		//Reduce m and n to its lowest terms
		long gcd = gcd(m,n);
		if (gcd != 0) {
			m /= gcd;
			n /= gcd;
		}
		// Leave these last lines in place:
		num = Math.toIntExact(m); // will throw ArithmeticException if out of range
		den = Math.toIntExact(n);
	}

	public static final Rational ZERO = new Rational(0,1);
	public static final Rational ONE = new Rational (1,1);
	public static final Rational TWO = new Rational (2,1);
	public static final Rational HALF = new Rational (1,2);

	@Override
	public String toString() {
		return num + "/" + den;
	}

	/**
	 * Return the rational with the given output.
	 * This method should accept strings of the form m/n
	 * so that <code>r.equals(fromString(r.toString())</code> returns true
	 * @param s string, must not be null
	 * @exception IllegalArgumentException if there is no '/' in the string, or the denominator is zero
	 * @exception NumberFormatException if either number is badly formatted
	 * @return rational described by the string
	 * @exception ArithmeticException if the rational number cannot be represented.
	 * @exception NullPointerException if the parameter is null
	 */
	public static Rational fromString(String s) {
		//If the string is null, return null
		if(s == null) throw new NullPointerException();
		//Get the slash index
		int slashInd = s.indexOf('/');
		//If there is no slash index, throw an exception
		if(slashInd == -1) throw new IllegalArgumentException();
		//Obtain the sub strings
		String sNumer = s.substring(0,slashInd);
		String sDenom = s.substring(slashInd + 1);
		try {
			//Try parsing the substrings as integers
			int iNumer = Integer.parseInt(sNumer);
			int iDenom = Integer.parseInt(sDenom);
				//If the denominator is zero, throw an exception
			if (iDenom == 0) throw new ArithmeticException();
			//Try to create the output; if successful, return
			Rational output = new Rational(iNumer, iDenom);
			return output;
		}
		catch(NumberFormatException e) {
			throw e;
		}
		catch(IllegalArgumentException e) {
			throw e;
		}
		catch(ArithmeticException e) {
			throw e;
		}
		catch(Exception e){
			throw e;
		}
	}

	/**
	 * Convert this rational to its closest double approximation.
	 * @return the closest double approximation
	 */
	public double asDouble() {
		return (double)this.num / ((double)this.den);
	}

	@Override
	public boolean equals(Object x) {
		if (x instanceof Rational) {
			return ((Rational)x).den == this.den && ((Rational)x).num == this.num;
		}
		else return false;	
	}

	@Override
	public int hashCode() {
		return Double.hashCode(asDouble());
	}

	@Override
	public int compareTo(Rational r) {
		if (this.asDouble() < r.asDouble()) return -1;
		else if (this.asDouble() > r.asDouble()) return 1;
		else return 0;
	}

	/**
	 * Return the sum of this rational and the argument.
	 * @param r rational to add, must not be null
	 * @return rational that is the number of this and r.
	 * @exception ArithmeticException if the resulting rational cannot be
	 * represented as m/n where both m and n are ints and n is positive.
	 */
	public Rational add(Rational r) {
		//Handle null case
		if (r == null) throw new NullPointerException();
		//try to add the rationals
		try {
			Rational rOut = new Rational(((long)(r.den))*(this.num)+((long)(this.den))*(r.num), ((long)(this.den))*(r.den));
			return rOut;
		}
		catch(ArithmeticException e) {
			throw e;
		}
	}
	
	/**
	 * Return the negative of this rational.
	 * @return rational that is this rational multiplied by -1
	 * @exception ArithmeticException if the resulting rational cannot be
	 * represented as an integer.
	 */
	public Rational neg() {
		//Handle potential overflow case
		if (this.num == Integer.MIN_VALUE)throw new ArithmeticException();
		//Otherwise, flip the sign
		return new Rational(-1*this.num, this.den);
	}
	
	/**
	 * Return the product of this rational and the argument.
	 * @param r rational to multiply, must not be null
	 * @return rational that is the product of this and r.
	 * @exception ArithmeticException if the resulting rational cannot be
	 * represented as m/n where both m and n are ints and n is positive.
	 */
	public Rational mul(Rational r) {
		//Handle null case
		if (r == null) throw new NullPointerException();
		try {
			Rational rOut = new Rational((long)(this.num)*(r.num),(long)(this.den)*(r.den));
			return rOut;
		}
		catch(ArithmeticException e) {
			throw e;
		}
	}
	
	/**
	 * Return the inverse of this rational.
	 * @return the inverse of this rational.
	 * @exception ArithmeticException if the resulting rational cannot be
	 * represented as m/n where both m and n are ints and n is positive.
	 */
	public Rational inv() {
		try {
			return new Rational(this.den, this.num);
		}
		catch(ArithmeticException e) {
			throw e;
		}
	}
}
