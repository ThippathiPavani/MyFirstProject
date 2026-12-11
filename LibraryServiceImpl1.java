package com.library;

public class LibraryServiceImpl1 implements LibraryService{
	Book[] books = new Book[2];
	int count = 0;

	
	public void createBook(Book book) {
		if (count < books.length) {
			books[count] = book;
			count++;
			System.out.println("Book added successfully");
		} else {
			System.out.println("Sorry library is full go for another!!!!!!!!!1");
			return;
		}
	}

	public void updateBook(int bookId, String bookName, String author, double price, int year) {
		System.out.println("request for updating book!!!!");

		for (int i = 0; i < count; i++) {
			if (bookId == books[i].getBookid()) {
				Book book = books[i];
				book.setBookname(bookName);
				book.setAuthor(author);
				book.setPrice(price);
				book.setYear(year);
				System.out.println("book updated successully");
				return;
			}
		}
}
		
	public void deleteBook(int bookId) {
		System.out.println("request for delete!!!!!!!!!!!!!");
		
		for (int i = 0; i < count; i++) {
			if(bookId==books[i].getBookid()) {
				for(int j=i;j<count-1;j++) {
					books[j]=books[j+1];
				}
				books[count-1]=null;
				count--;
				return;
			}
		}
	}

	public void FindBookById(int bookId) {
		System.out.println("===================================");
		System.out.println("request for finding a book by id");
		boolean flag = false;
		for (int i = 0; i < count; i++) {
			if (bookId == books[i].getBookid()) {
				books[i].displayBook();
				flag = true;
				return;
			}
		}
		if (!flag) {
			System.out.println(" book not found please provide valid bookID");
		}

		System.out.println("===================================");
	}
       public void FindAllBooks() {
		System.out.println("===================================");

		System.out.println("request for diaplay all books");
		for (int i = 0; i < count; i++) {
			Book book = books[i];
			book.displayBook();
		}
		System.out.println("===================================");
	}
}

	





