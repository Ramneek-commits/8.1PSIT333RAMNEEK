package web.service;

/**
 STEM math question logic.
 */
public class MathQuestionService {

	private static Double parseNumber(String value) {
		if (value == null) {
			return null;
		}

		value = value.trim();

		if (value.isEmpty()) {
			return null;
		}

		try {
			return Double.valueOf(value);
		} catch (NumberFormatException e) {
			return null;
		}
	}

	/**
	 * Q1 Add
	 */
	public static double q1Addition(String number1, String number2) {
		Double n1 = parseNumber(number1);
		Double n2 = parseNumber(number2);

		if (n1 == null || n2 == null) {
			return Double.NaN;
		}

		return n1 + n2;
	}

	/**
	 * Q2 Sub
	 */
	public static double q2Subtraction(String number1, String number2) {
		Double n1 = parseNumber(number1);
		Double n2 = parseNumber(number2);

		if (n1 == null || n2 == null) {
			return Double.NaN;
		}

		return n1 - n2;
	}

	/**
	 * Q3 Mul
	 */
	public static double q3Multiplication(String number1, String number2) {
		Double n1 = parseNumber(number1);
		Double n2 = parseNumber(number2);

		if (n1 == null || n2 == null) {
			return Double.NaN;
		}

		return n1 * n2;
	}

	public static boolean isCorrectAnswer(String userAnswer, double expectedAnswer) {
		Double user = parseNumber(userAnswer);

		if (user == null || Double.isNaN(expectedAnswer)) {
			return false;
		}

		return user == expectedAnswer;
	}
}