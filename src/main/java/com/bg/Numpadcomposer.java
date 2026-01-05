package com.bg;

import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.Button;
import org.zkoss.zul.Window;

public class Numpadcomposer extends SelectorComposer<Window>{
	
	@Wire
	Button b0,b1,b2,b3,b4,b5,b6,b7,b8,b9;
}
