package web.service;

import org.junit.Assert;
import org.junit.Test;

public class TestMathQuestionService {

	@Test
	public void testQ1AdditionValid() {
		Assert.assertEquals(3.0, MathQuestionService.q1Addition("1", "2"), 0.0);
	}

	@Test
	public void testQ2SubtractionValid() {
		Assert.assertEquals(2.0, MathQuestionService.q2Subtraction("5", "3"), 0.0);
	}

	@Test
	public void testQ3MultiplicationValid() {
		Assert.assertEquals(12.0, MathQuestionService.q3Multiplication("3", "4"), 0.0);
	}

	@Test
	public void testQ1AdditionEmptyInput() {
		Assert.assertTrue(Double.isNaN(MathQuestionService.q1Addition("", "2")));
	}

	@Test
	public void testQ1AdditionNullInput() {
		Assert.assertTrue(Double.isNaN(MathQuestionService.q1Addition(null, "2")));
	}

	@Test
	public void testQ2SubtractionInvalidInput() {
		Assert.assertTrue(Double.isNaN(MathQuestionService.q2Subtraction("abc", "2")));
	}

	@Test
	public void testQ3MultiplicationSpacesInput() {
		Assert.assertTrue(Double.isNaN(MathQuestionService.q3Multiplication(" ", "4")));
	}

	@Test
	public void testCorrectAnswerTrue() {
		Assert.assertTrue(MathQuestionService.isCorrectAnswer("7", 7.0));
	}

	@Test
	public void testCorrectAnswerFalse() {
		Assert.assertFalse(MathQuestionService.isCorrectAnswer("8", 7.0));
	}

	@Test
	public void testCorrectAnswerInvalidUserInput() {
		Assert.assertFalse(MathQuestionService.isCorrectAnswer("abc", 7.0));
	}
}