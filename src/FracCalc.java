import java.util.Scanner;

import edu.uwm.cs251.Rational;

public class FracCalc {

	public static void main(String[] args) {
		try (Scanner s = new Scanner(System.in)) {
			while (true) {
				String userIn, cmd;
				int opInd;
				boolean bValid = false;
				do {
					//Prompt User
					System.out.println("Type a fraction an operation (e.g. '+') and another fraction: ");
					userIn = s.nextLine();
					//Find the operators (Assignment assumes spaces are provided)
					opInd = userIn.indexOf(' ') + 1;
						//Still going to add this fail-safe
					if (opInd < 0) cmd = "ERROR";
					else cmd = "" + userIn.charAt(opInd);
						//Ensure a valid operator is given
					if (cmd.equals("+") || cmd.equals("-") || cmd.equals("/") || cmd.equals("*")) bValid = true;
					else System.out.println("Please include a valid operator: + - * /");
				} while(!bValid);
				if(cmd.equals("+")) {		//ADD CASE
					try {
						Rational r1 = Rational.fromString(userIn.substring(0,opInd-1));
						Rational r2 = Rational.fromString(userIn.substring(opInd+2));
						Rational sum = r1.add(r2);
						System.out.println("Result is " + sum + " aka " + sum.asDouble());
					}
					catch(Exception e) {
						System.out.println("ERROR");
					}
				}
				else if (cmd.equals("-")) {	//Subtract Case
					try {
						Rational r1 = Rational.fromString(userIn.substring(0,opInd-1));
						Rational r2 = Rational.fromString(userIn.substring(opInd+2));
						Rational sum = r1.add(r2.neg());
						System.out.println("Result is " + sum + " aka " + sum.asDouble());
					}
					catch(Exception e) {
						System.out.println("ERROR");
					}
				}
				else if (cmd.equals("*")) {	//Mult Case
					try {
						Rational r1 = Rational.fromString(userIn.substring(0,opInd-1));
						Rational r2 = Rational.fromString(userIn.substring(opInd+2));
						Rational prod = r1.mul(r2);
						System.out.println("Result is " + prod + " aka " + prod.asDouble());
					}
					catch(Exception e) {	//Divide Case
						System.out.println("ERROR");
					}
				}
				else if (cmd.equals("/")) {
					try {
						Rational r1 = Rational.fromString(userIn.substring(0,opInd-1));
						Rational r2 = Rational.fromString(userIn.substring(opInd+2));
						Rational prod = r1.mul(r2.inv());
						System.out.println("Result is " + prod + " aka " + prod.asDouble());
					}
					catch(Exception e) {
						System.out.println("ERROR");
					}
				}
			}
		}

	}

}
