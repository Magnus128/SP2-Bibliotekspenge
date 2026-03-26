import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NetTitleTest {

	@Test
	void twentyFiveShouldReturnZero() {
		// Arrange
		var eBook = new EBook("", LiteratureType.FAG, 0, 0,
				25, 0, false);
		// Act
		int actual = eBook.getUseFactor();
		int expected = 0;
		// Assert
		assertEquals(expected, actual);
	}

	@Test
	void twentySixShouldReturnFifty() {
		// Arrange
		var eBook = new EBook("", LiteratureType.FAG, 0, 0,
				26, 0, false);
		// Act
		int actual = eBook.getUseFactor();
		int expected = 50;
		// Assert
		assertEquals(expected, actual);
	}

	@Test
	void SeventyFiveShouldReturnFifty() {
		// Arrange
		var eBook = new EBook("", LiteratureType.FAG, 0, 0,
				75, 0, false);
		// Act
		int actual = eBook.getUseFactor();
		int expected = 50;
		// Assert
		assertEquals(expected, actual);
	}

	@Test
	void SeventySixShouldReturnHundred() {
		// Arrange
		var eBook = new EBook("", LiteratureType.FAG, 0, 0,
				76, 0, false);
		// Act
		int actual = eBook.getUseFactor();
		int expected = 100;
		// Assert
		assertEquals(expected, actual);
	}

	@Test
	void HundredAndFiftyShouldReturnHundred() {
		// Arrange
		var eBook = new EBook("", LiteratureType.FAG, 0, 0,
				150, 0, false);
		// Act
		int actual = eBook.getUseFactor();
		int expected = 100;
		// Assert
		assertEquals(expected, actual);
	}

	@Test
	void HundredAndFiftyOneShouldReturnHundredAndFifty() {
		// Arrange
		var eBook = new EBook("", LiteratureType.FAG, 0, 0,
				151, 0, false);
		// Act
		int actual = eBook.getUseFactor();
		int expected = 150;
		// Assert
		assertEquals(expected, actual);
	}

	@Test
	void FourHundredShouldReturnHundredAndFifty() {
		// Arrange
		var eBook = new EBook("", LiteratureType.FAG, 0, 0,
				400, 0, false);
		// Act
		int actual = eBook.getUseFactor();
		int expected = 150;
		// Assert
		assertEquals(expected, actual);
	}

	@Test
	void FourHundredAndOneShouldReturnTwoHundred() {
		// Arrange
		var eBook = new EBook("", LiteratureType.FAG, 0, 0,
				401, 0, false);
		// Act
		int actual = eBook.getUseFactor();
		int expected = 200;
		// Assert
		assertEquals(expected, actual);
	}

	@Test
	void ThousandShouldReturnTwoHundred() {
		// Arrange
		var eBook = new EBook("", LiteratureType.FAG, 0, 0,
				1000, 0, false);
		// Act
		int actual = eBook.getUseFactor();
		int expected = 200;
		// Assert
		assertEquals(expected, actual);
	}

	@Test
	void ThousandAndOneShouldReturnTwoHundredAndFifty() {
		// Arrange
		var eBook = new EBook("", LiteratureType.FAG, 0, 0,
				1001, 0, false);
		// Act
		int actual = eBook.getUseFactor();
		int expected = 250;
		// Assert
		assertEquals(expected, actual);
	}

	@Test
	void TwoThousandShouldReturnTwoHundredAndFifty() {
		// Arrange
		var eBook = new EBook("", LiteratureType.FAG, 0, 0,
				2000, 0, false);
		// Act
		int actual = eBook.getUseFactor();
		int expected = 250;
		// Assert
		assertEquals(expected, actual);
	}

	@Test
	void TwoThousandAndOneShouldReturnFiveHundred() {
		// Arrange
		var eBook = new EBook("", LiteratureType.FAG, 0, 0,
				2001, 0, false);
		// Act
		int actual = eBook.getUseFactor();
		int expected = 500;
		// Assert
		assertEquals(expected, actual);
	}

	@Test
	void FiveThousandShouldReturnFiveHundred() {
		// Arrange
		var eBook = new EBook("", LiteratureType.FAG, 0, 0,
				5000, 0, false);
		// Act
		int actual = eBook.getUseFactor();
		int expected = 500;
		// Assert
		assertEquals(expected, actual);
	}

	@Test
	void FiveThousandAndOneShouldReturnSevenHundredAndFifty() {
		// Arrange
		var eBook = new EBook("", LiteratureType.FAG, 0, 0,
				5001, 0, false);
		// Act
		int actual = eBook.getUseFactor();
		int expected = 750;
		// Assert
		assertEquals(expected, actual);
	}

	@Test
	void TenThousandShouldReturnSevenHundredAndFifty() {
		// Arrange
		var eBook = new EBook("", LiteratureType.FAG, 0, 0,
				10000, 0, false);
		// Act
		int actual = eBook.getUseFactor();
		int expected = 750;
		// Assert
		assertEquals(expected, actual);
	}

	@Test
	void TenThousandAndOneShouldReturnThousand() {
		// Arrange
		var eBook = new EBook("", LiteratureType.FAG, 0, 0,
				10001, 0, false);
		// Act
		int actual = eBook.getUseFactor();
		int expected = 1000;
		// Assert
		assertEquals(expected, actual);
	}
}