package com.bg;

import java.util.Locale;

import org.zkoss.web.Attributes;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Sessions;
import org.zkoss.zk.ui.event.EventListener;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.Button;
import org.zkoss.zul.Window;

public class TestLocale extends SelectorComposer<Window>{
	
	@Wire
	Window popup;
	
	@Wire
	Button hindi;
	Button japanese;
	
//	@Listen("onClick=#locale_hi")
	@Listen("onClick=#hindi")
	public void setLocaleHI() {
		Locale locale=new Locale("hi","IN");
		Sessions.getCurrent().setAttribute(Attributes.PREFERRED_LOCALE, locale);
		
		popup.detach();
//		Executions.sendRedirect("");
	}
	
	@Listen("onClick=#japanese")
	public void setLocaleJP() {
		Locale locale=new Locale("ja","JP");
		Sessions.getCurrent().setAttribute(Attributes.PREFERRED_LOCALE, locale);
		Executions.sendRedirect("");
		
		popup.detach();
	}
	
	
	
	@Override
	public void doAfterCompose(Window comp) throws Exception {

		super.doAfterCompose(comp);
		popup.doModal();
	}
}
