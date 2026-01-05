package aaa.tictactoe;

import java.text.NumberFormat;
import java.util.Locale;

import org.zkoss.zul.Image;
import org.zkoss.util.media.Media;
import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.HtmlBasedComponent;
import org.zkoss.zk.ui.event.Events;
import org.zkoss.zk.ui.event.UploadEvent;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zul.Button;
import org.zkoss.zul.Label;
import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listheader;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.ListitemRenderer;
import org.zkoss.zul.Messagebox;

public class RandererExample implements ListitemRenderer<String[]>{
	
	@Override
	public void render(Listitem row, String[] data, int index) throws Exception {
		// TODO Auto-generated method stub
		row.appendChild(new Listcell(data[0]));
		row.appendChild(new Listcell(data[1]));
		row.appendChild(new Listcell(data[2]));
	
		
		NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));


		String formattedBalance = currencyFormat.format(Double.valueOf(data[3]));

		Listcell cell = new Listcell(formattedBalance);

		if (Double.valueOf(data[3]) <= 25000) {
		    cell.setStyle("color: red");
		} else {
		    cell.setStyle("color: green");
		}

		row.appendChild(cell);
		


		Button btn = new Button("Delete");
	    Listcell cell1 = new Listcell();
	    cell1.appendChild(btn);
	    row.appendChild(cell1);
	   
	    btn.addEventListener("onClick", event -> {
        
//            row.getListbox().removeChild(row);
	    	Events.postEvent("onDelete",row.getListbox(),data);
        });
	    
	    
	    Button upload = new Button("Pic");
        upload.setUpload("true");

        Listcell cell2 = new Listcell();
        cell2.appendChild(upload);
        row.appendChild(cell2);

        Listcell imgCell = new Listcell();
        Image img=new Image();
        img.setWidth("60px");
        img.setHeight("60px");
        imgCell.appendChild(img);
        row.appendChild(imgCell);

    
        upload.addEventListener("onUpload", ev -> {
            UploadEvent ue = (UploadEvent) ev;
            Media media = ue.getMedia();
            
            img.setContent((org.zkoss.image.Image) media);
            
            
        });
	    
		
	}

}
