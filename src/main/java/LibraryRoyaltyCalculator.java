public class LibraryRoyaltyCalculator {
	static void main(String[] args) {
		Author author = new Author("Olga Ravn");
		author.addTitle(new PrintedBook("Celestine", LiteratureType.SKØN, 140, 166));
		author.addTitle(new AudioBook("Celestine", LiteratureType.SKØN, 140, 192));
		author.addTitle(new PrintedBook("Alt om myrer", LiteratureType.FAG, 40, 78));

		System.out.println(author.getName() + ":  " + author.calculateRoyalties() + "kr");
	}
}
