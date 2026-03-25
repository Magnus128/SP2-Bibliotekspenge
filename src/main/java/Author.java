import java.util.ArrayList;

public class Author {
	private String name;
	private ArrayList<Title> titles;

	public Author(String name) {
		this.name = name;
		this.titles = new ArrayList<>();
	}

	public void addTitle(Title title) {
		titles.add(title);
	}

	public double calculateRoyalties() {
		double royalties = 0;
		for (Title t : titles) {
			royalties += t.calculateRoyalty();
		}
		return Math.floor(royalties * 100) / 100;
	}

	public String getName() {
		return name;
	}
}
