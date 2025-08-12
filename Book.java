public class Book {
    private String title;
    private int releaseYear;
    private String author;
    private int pages;

    public Book(String title, int releaseYear, String author, int pages) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.author = author;
        this.pages = pages;
    }
    public boolean isBig() {
        return pages > 500;
    }
    public boolean matches(String word) {
        return title.toLowerCase().contains(word.toLowerCase()) ||
                author.toLowerCase().contains(word.toLowerCase());
    }
    public int estimatePrice() {
        int basePrice = pages * 3;
        return Math.max(basePrice, 250);
    }
    public String getTitle() {
        return title;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public String getAuthor() {
        return author;
    }

    public int getPages() {
        return pages;
    }
}