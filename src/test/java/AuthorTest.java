import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.text.DecimalFormat;

import static org.junit.jupiter.api.Assertions.*;

class AuthorTest {

	Author author;
	@BeforeEach
	void setUp() {
		// Arrange
		author = new Author("Olga Ravn");
		author.addTitle(new PrintedBook("Celestine", LiteratureType.SKØN, 140, 166));
		author.addTitle(new AudioBook("Celestine", LiteratureType.SKØN, 140, 192));
	}

	@Test
	void calculateRoyalties() {
		// Act
		double actual = author.calculateRoyalties();
		double expected = 4213.64;

		// Assert
		assertEquals(expected, actual);
	}
}