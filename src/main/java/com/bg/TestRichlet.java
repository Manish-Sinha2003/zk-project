package com.bg;

import org.zkoss.zk.ui.GenericRichlet;
import org.zkoss.zk.ui.Page;
import org.zkoss.zul.Button;
import org.zkoss.zul.Include;
import org.zkoss.zul.Label;
import org.zkoss.zul.Window;

public class TestRichlet extends GenericRichlet {
	@Override
	public void service(Page page) throws Exception {
		// TODO Auto-generated method stub
		
		page.setTitle("Richlet Test");
		
		final Window w=new Window("Richlet Test Again", "normal", false);
		
		
		Include inc=new Include("/numpad.zul");
		inc.setParent(w);
		
		
		final Label l1=new Label("Hello World");
		w.appendChild(l1);
		
		final Label l=new Label("Another label");
		w.appendChild(l);
		
		final Button b=new Button("Change");
		b.setParent(w);
		
		w.setPage(page);
	}
}
