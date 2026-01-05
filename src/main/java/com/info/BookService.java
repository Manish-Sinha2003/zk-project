package com.info;

import java.util.List;

public interface BookService {
	
	public List<BookEntity> findAll();
	
	public List<BookEntity> search(String str);
}
