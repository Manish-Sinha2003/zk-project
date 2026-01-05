package com.info;

import java.util.ArrayList;
import java.util.List;

import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.Button;
import org.zkoss.zul.Image;
import org.zkoss.zul.Label;
import org.zkoss.zul.ListModel;
import org.zkoss.zul.ListModelList;
import org.zkoss.zul.Listbox;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.Textbox;
import org.zkoss.zul.Window;

public class SearchController extends SelectorComposer<Window>{
	
	@Wire
	Listbox itemList;
	
	@Wire
	Label l1;
	@Wire
	Label l2;
	@Wire
	Label l3;
	@Wire
	Image l4;
	
	@Wire
	Button bSearch;
	
	@Wire
	Button bSearchAll;
	
	@Wire
	Button insertDataButton;
	
	@Wire
	Textbox tSearchBox;
	
	@Wire
	Textbox authorName;
	
	@Wire
	Textbox price;
	
	@Wire
	Textbox genre;
	
	List<BookEntity> bookList=new ArrayList<>();
	BookImplement bookService = new BookImplement();
	ListModelList<BookEntity> dataModel = new ListModelList<>();
	
	@Listen("onClick=#bSearch")
	public void searchBar() {
	
		bookList=bookService.search(tSearchBox.getText());
		ListModelList<BookEntity> dataModel = new ListModelList<>(bookList);
		
		itemList.setModel(dataModel);
	}
	
	@Override
	public void doAfterCompose(Window comp) throws Exception {
		// TODO Auto-generated method stub
		super.doAfterCompose(comp);
		dataModel.addAll(bookList);
		dataModel.setMultiple(true);
		itemList.setModel(dataModel);
	}
	
	@Listen("onClick=#bSearchAll")
	public void searchAllBar() {
	
		List<BookEntity> bookList=bookService.findAll();
		dataModel.addAll(bookList);
		
		itemList.setModel(dataModel);
	}
	
	
	@Listen("onSelect=#itemList")
	public void inBookSelect() {
		Listitem item=itemList.getSelectedItem();
		BookEntity selectedBook=(BookEntity)item.getValue();
		l1.setValue(selectedBook.getAuthor());
		l2.setValue(selectedBook.getGenre());
		l3.setValue(selectedBook.getPrice()+"");
		String imageUrl = selectedBook.getImage();
		
		if (imageUrl != null && !imageUrl.isEmpty()) {
            l4.setSrc(imageUrl); 
        } else {
            l4.setSrc("/images/default.png");
        }
	}
	
	@Listen("onClick=#insertDataButton")
	public void save() {

		BookEntity book=new BookEntity();
		
		book.setBookId(6);
		book.setAuthor(authorName.getText());
		book.setGenre(genre.getText());
		book.setPrice(price.getValue());
		dataModel.add(book);
		alert("hello again"+dataModel.size());
		
	}
	
	
}
