package com.library;

public class Book {
	private int bookid;
	private String bookname;
	private String author;
	private double price;
	private int year;
	
	public void displayBook() {
		System.out.println("Book[bookid="+bookid+",bookname="+bookname+",author="+author+",price="+price+",year="+year+"]");
	}
	public Book(int bookid,String bookname,String author,double price,int year) {
		this.bookid=bookid;
		this.bookname=bookname;
		this.author=author;
		this.price=price;
		this.year=year;
	}
	public Book() {
		
	}
	public int getBookid() {
		return bookid;
	}
	public void setBookid(int bookid) {
		this.bookid = bookid;
	}
	public String getBookname() {
		return bookname;
	}
	public void setBookname(String bookname) {
		this.bookname = bookname;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
}
	
	