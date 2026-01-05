package com.info;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class BookImplement implements BookService{
	
	private List<BookEntity> bookList=new ArrayList<>();
	private Connection con;
	
	public BookImplement() {
		
		try {
			con=BookConnection.getConnection();
			Statement stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery("select * from Books");
			
			while(rs.next()) {
				bookList.add(new BookEntity(rs.getInt("book_Id"), rs.getString("title"), rs.getString("author"),
						rs.getString("genre"), rs.getString("price"), rs.getInt("publish_year"),rs.getString("image")));
			}
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public List<BookEntity> findAll(){
		return bookList;
	}
	
	public List<BookEntity> search(String keyword){
		List<BookEntity> result=new LinkedList<>();
		if(keyword==null ||"".equals(keyword)) {
			return bookList;
		}else {
			for(BookEntity be:bookList) {
				if(be.getAuthor().toLowerCase().contains(keyword.toLowerCase())
						||be.getGenre().toLowerCase().contains(keyword.toLowerCase())) {
					result.add(be);
				}
			}
		}
		return result;
	}
}
