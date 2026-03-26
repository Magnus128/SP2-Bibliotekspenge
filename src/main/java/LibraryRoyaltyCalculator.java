public class LibraryRoyaltyCalculator {
	static void main(String[] args) {
		Author author = new Author("Olga Ravn");
		author.addTitle(new PrintedBook("Celestine", LiteratureType.SKØN, 140, 166));
		author.addTitle(new AudioBook("Celestine", LiteratureType.SKØN, 140, 192));
		author.addTitle(new PrintedBook("Alt om myrer", LiteratureType.FAG, 40, 78));

		Author author1 = new Author("Anders Andersen");
		author1.addTitle(new PrintedBook("Rejsen", LiteratureType.SKØN, 160, 323));
		author1.addTitle(new AudioBook("Rejsen", LiteratureType.SKØN, 160, 386));
		author1.addTitle(new EBook("Rejsen", LiteratureType.SKØN, 97, 50, 523, 360000, false));
		author1.addTitle(new EAudioBook("Rejsen", LiteratureType.SKØN, 97, 50, 304, 325));


		System.out.println(author.getName() + ":  " + author.calculateRoyalties() + "kr");
		System.out.println(author1.getName() + ":  " + author1.calculateRoyalties() + "kr");
	}
}
