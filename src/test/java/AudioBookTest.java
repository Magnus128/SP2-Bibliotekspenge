import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AudioBookTest {

	@Test
	void calculatePoints() {
		// Arrange
		var audioBook = new AudioBook("Fiskerens håndbog", LiteratureType.FAG, 210, 789);
		// Act
		double actual = audioBook.calculatePoints();
		double expected = 82845;
		// Assert
		assertEquals(expected, actual);
	}
}