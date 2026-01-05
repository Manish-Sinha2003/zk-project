package com.bg;

import java.beans.EventSetDescriptor;

import org.zkoss.zk.ui.HtmlMacroComponent;
import org.zkoss.zk.ui.event.Events;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zk.ui.util.Clients;
import org.zkoss.zul.Button;
import org.zkoss.zul.Textbox;

public class Header extends HtmlMacroComponent{
	
	@Wire
	Button b1,b2;
	
	@Wire
	Textbox tusername,tpassword;
	
	public Header() {
		setMacroURI("/WEB-INF/macros/numpad.zul");
	}
	
	@Override
	public void afterCompose() {
		// TODO Auto-generated method stub
		super.afterCompose();
		Clients.showNotification("Hello Micro");
		b1.addForward(Events.ON_CLICK,this,"onSubmit");
	}
	
	public void setUserName(String str) {
		tusername.setValue(str);
	}
	
	public void setPassword(String str) {
	
		tpassword.setValue(str);
	}
	
	@Listen("onClick=#b2")
	public void reset() {
		tusername.setValue("");
		tpassword.setValue("");
	}
	
}
