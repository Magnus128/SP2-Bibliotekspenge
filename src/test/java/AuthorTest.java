import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.text.DecimalFormat;

import static org.junit.jupiter.api.Assertions.*;

class AuthorTest {




	@Test
	void calculateRoyalties() {
		// Arrange
		Author author = new Author("Olga Ravn");
		author.addTitle(new PrintedBook("Celestine", LiteratureType.SKØN, 140, 166));
		author.addTitle(new AudioBook("Celestine", LiteratureType.SKØN, 140, 192));

		Author author1 = new Author("Lars Larsen");
		author1.addTitle(new AudioBook("Fiskerens håndbog", LiteratureType.FAG, 210, 789));

		Author author2 = new Author("Anders Andersen");
		author2.addTitle(new EBook("Rejsen", LiteratureType.LYRIK, 97, 24,
				203, 140000, false));

		Author author3 = new Author("Hans Hansen");
		author3.addTitle(new EBook("Arnes tur i skoven", LiteratureType.BI, 74, 34,
				158, 90000, true));

		Author author4 = new Author("Jens Jensen");
		author4.addTitle(new EAudioBook("Fiskeren", LiteratureType.SKØN, 78, 68,
				867, 407));

		// Act
		double actual = author.calculateRoyalties();
		double expected = 4213.64;

		double actual1 = author1.calculateRoyalties();
		double expected1 = 5598.16;

		double actual2 = author2.calculateRoyalties();
		double expected2 = 12626.42;

		double actual3 = author3.calculateRoyalties();
		double expected3 = 5572.62;

		double actual4 = author4.calculateRoyalties();
		double expected4 = 13535.41;

		// Assert
		assertEquals(expected, actual);
		assertEquals(expected1, actual1);
		assertEquals(expected2, actual2);
		assertEquals(expected3, actual3);
		assertEquals(expected4, actual4);
	}
}