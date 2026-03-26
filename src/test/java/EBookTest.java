import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EBookTest {
	@Test
	void calculatePages() {
		// Arrange
		var eBook = new EBook("Rejsen", LiteratureType.LYRIK, 97, 24,
				203, 140000, false);
		// Act
		double actual = eBook.calculatePages();
		double expected = 97.77777777777777;
		// Assert
		assertEquals(expected, actual);
	}

	@Test
	void calculatePoints() {
		// Arrange
		var eBook = new EBook("Rejsen", LiteratureType.LYRIK, 97, 24,
				203, 140000, false);
		// Act
		double actual = eBook.calculatePoints();
		double expected = 186853.3333333333;
		// Assert
		assertEquals(expected, actual);
	}
}