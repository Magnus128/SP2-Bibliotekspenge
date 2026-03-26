import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PrintedBookTest {

	@Test
	void calculatePoints() {
		// Arrange
		var printedBook = new PrintedBook("Celestine", LiteratureType.SKØN, 140, 166);
		// Act
		double actual = printedBook.calculatePoints();
		double expected = 39508;
		// Assert
		assertEquals(expected, actual);
	}
}