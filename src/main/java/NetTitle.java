public abstract class NetTitle extends Title {
	protected int availability;
	protected int reach;
	protected int use;

	public NetTitle(String title, LiteratureType literatureType, int availability, int reach, int use) {
		super(title, literatureType);
		this.availability = availability;
		this.reach = reach;
		this.use = use;
	}

	protected int getUseFactor() {
		if (use < 26) return 0;
		if (use < 76) return 50;
		if (use < 151) return 100;
		if (use < 401) return 150;
		if (use < 1001) return 200;
		if (use < 2001) return 250;
		if (use < 5001) return 500;
		if (use < 10001) return 750;
		return 1000;
	}
}
