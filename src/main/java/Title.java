public abstract class Title {
	private String title;
	private LiteratureType literatureType;
	private static final double RATE = 0.067574;

	public Title(String title, LiteratureType literatureType) {
		this.title = title;
		this.literatureType = literatureType;
	}

	public double calculateRoyalty() {
		return calculatePoints() * RATE;
	}

	 protected abstract double calculatePoints();

	protected double convertLiteratureType() {
		switch(literatureType) {
			case LiteratureType.BI:
				return 3;
			case LiteratureType.TE:
				return 3;
			case LiteratureType.LYRIK:
				return 6;
			case LiteratureType.SKØN:
				return 1.7;
			case LiteratureType.FAG:
				return 1;
			default:
				return 0;
		}
	}
}
