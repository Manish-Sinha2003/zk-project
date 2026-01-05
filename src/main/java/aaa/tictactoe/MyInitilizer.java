package aaa.tictactoe;

import java.util.Map;

import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Page;
import org.zkoss.zk.ui.util.Initiator;

public class MyInitilizer implements Initiator{
	
	@Override
	public void doInit(Page arg0, Map<String, Object> arg1) throws Exception {
		// TODO Auto-generated method stub
		String cu=(String)Executions.getCurrent().getSession().getAttribute("currentUserName");
		  
	    if(cu==null || cu.equals("")) {
	    	Executions.sendRedirect("index.zul");
	    }
	}
	
}
