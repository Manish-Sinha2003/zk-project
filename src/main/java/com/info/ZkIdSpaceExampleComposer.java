package com.info;

import java.util.Collection;

import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.Path;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.Button;
import org.zkoss.zul.Window;

public class ZkIdSpaceExampleComposer extends SelectorComposer <Window>{

	@Wire
	Button b2;
	
	
	
	@Override
	public void doAfterCompose(Window comp) throws Exception {
		super.doAfterCompose(comp);
		b2.setLabel("test");
		Button b1=(Button)b2.getFellow("b1");
		Collection<Component> fellows=b2.getFellows();
		for(Component c:fellows) {
			System.out.println(c.getClass()+",id="+c.getId());
		}
		b1.setLabel("hello");
		b1.getSpaceOwner();
	
		
		Window w2=(Window)b2.getSpaceOwner().getFellow("w2");
		
		Button b3=(Button)w2.getFellow("b3");
		b3.setLabel("hi");
		Button b4=(Button) Path.getComponent("/w1/b4");
		b4.setLabel("changed by path");

	}

}
