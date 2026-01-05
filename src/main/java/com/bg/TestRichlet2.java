package com.bg;

import org.zkoss.zk.ui.GenericRichlet;
import org.zkoss.zk.ui.Page;
import org.zkoss.zk.ui.Richlet;
import org.zkoss.zk.ui.RichletConfig;
import org.zkoss.zk.ui.metainfo.LanguageDefinition;
import org.zkoss.zul.Button;
import org.zkoss.zul.Label;
import org.zkoss.zul.Window;

public class TestRichlet2 implements Richlet {
	@Override
	public void service(Page page)  {

		
		page.setTitle("Richlet Test");
		
		final Window w=new Window("Richlet Test Again", "normal", false);
		new Label("Hello World");
		final Label l=new Label("Another label");
		w.appendChild(l);
		
		final Button b=new Button("Chnage");
		b.setParent(w);
		
		w.setPage(page);
	}
	
	@Override
	public LanguageDefinition getLanguageDefinition() {
		return LanguageDefinition.lookup("xul/html");
	}
	
	@Override
	public void destroy() {

		
	}

	@Override
	public void init(RichletConfig arg0) {

		
	}
	
	
	
}
