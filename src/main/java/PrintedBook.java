public class PrintedBook extends PhysicalTitle{
	private int pages;

	public PrintedBook(String title, LiteratureType literatureType, int copies, int pages) {
		super(title, literatureType, copies);
		this.pages = pages;
	}

	@Override
	protected double calculatePoints() {
		return pages * convertLiteratureType() * copies;
	}
}
