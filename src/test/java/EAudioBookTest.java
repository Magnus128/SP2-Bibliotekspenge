import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EAudioBookTest {
	@Test
	void calculatePoints() {
		// Arrange
		var eAudioBook = new EAudioBook("Fiskeren", LiteratureType.SKØN, 78, 68,
				867, 407);
		// Act
		double actual = eAudioBook.calculatePoints();
		double expected = 200305.05;
		// Assert
		assertEquals(expected, actual);
	}

}