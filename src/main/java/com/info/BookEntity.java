package com.info;

public class BookEntity {
	
	private int bookId;
    private String title;
    private String author;
    private String genre;
    private String price;
    private int publishYear;
	private String image;
    
	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public void setPrice(String string) {
		this.price = string;
	}

	public void setPublishYear(int publishYear) {
		this.publishYear = publishYear;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public BookEntity(int bookId, String title, String author, String genre, String price, int publishYear,String image) {
		super();
		this.bookId = bookId;
		this.title = title;
		this.author = author;
		this.genre = genre;
		this.price = price;
		this.publishYear = publishYear;
		this.image=image;
	}
	
	public BookEntity() {
		
	}

	public int getBookId() {
		return bookId;
	}

	public String getTitle() {
		return title;
	}

	public String getAuthor() {
		return author;
	}

	public String getGenre() {
		return genre;
	}

	public String getPrice() {
		return price;
	}

	public int getPublishYear() {
		return publishYear;
	}
	
	

	public String getImage() {
		return image;
	}

	@Override
	public String toString() {
		return "BookEntity [bookId=" + bookId + ", title=" + title + ", author=" + author + ", genre=" + genre
				+ ", price=" + price + ", publishYear=" + publishYear + ", image=" + image + "]";
	}
	
	

	
    
    
}
