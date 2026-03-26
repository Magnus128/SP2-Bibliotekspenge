public abstract class PhysicalTitle extends Title{
	protected int copies;

	public PhysicalTitle(String title, LiteratureType literatureType, int copies) {
		super(title, literatureType);
		this.copies = copies;
	}
}
