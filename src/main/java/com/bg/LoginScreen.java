package com.bg;

import org.zkoss.zk.ui.HtmlMacroComponent;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zk.ui.util.Clients;
import org.zkoss.zul.Textbox;

public class LoginScreen extends HtmlMacroComponent{
	
	@Wire
	Textbox tusername;
	
	@Override
	public void afterCompose() {
		// TODO Auto-generated method stub
		super.afterCompose();
		Clients.showNotification("", isDisabledHostChanged());
	}
	
	public void setusername(String str) {
		tusername.setValue(str);
	}
}
