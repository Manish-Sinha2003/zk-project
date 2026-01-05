package aaa.tictactoe;

import java.util.ArrayList;

import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.Grid;
import org.zkoss.zul.ListModelArray;
import org.zkoss.zul.ListModelList;
import org.zkoss.zul.Listbox;
import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.Window;

public class ListBoxController extends SelectorComposer<Listbox>{
	
	
	
	public void doAfterCompose(Listbox comp) throws Exception{
		super.doAfterCompose(comp);
		
		String[][] fruits= new String[][]{
       	 {"Apple","Mango","Banana"},
       	 {"PineApple","Orange","Banana"},
       	 {"Apple","Mango","Banana"}
        };
        
        for(String[] fruit:fruits) {
        	Listitem row=new Listitem();
        	
        	for(String frt:fruit) {
        		row.appendChild(new Listcell(frt));
        	}
        	comp.appendChild(row);
        }
     
	}
	
}
