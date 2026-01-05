package com.otp;


import java.util.ArrayList;

import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.event.Event;
import org.zkoss.zk.ui.event.EventQueue;
import org.zkoss.zk.ui.event.EventQueues;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.Button;
import org.zkoss.zul.Textbox;
import org.zkoss.zul.Window;

import javassist.bytecode.analysis.Executor;

import org.zkoss.zk.ui.util.Clients;
import org.zkoss.zkmax.ui.select.annotation.Subscribe;

public class OTPComposer extends SelectorComposer<Window> {

    static String generatedOTP = "";
    ArrayList<String> list=new ArrayList<>();
    EventQueue<Event> que=EventQueues.lookup("OTP",EventQueues.APPLICATION,true);
    @Wire
    private Textbox enterOTP;
    
    @Wire
    private Button otpButton;

    // Generate random OTP when user clicks the "Generate OTP" button
    @Listen("onClick = #otpButton")
    public void otpGenerate() {
    	generateOTP() ;
    }


    
    @Subscribe(value="OTP",scope=EventQueues.APPLICATION)
    public void matchOtp(Event e) {
    
    	if(e.getName().equals("changeOTP")) {

    	}else if(e.getName().equals("submit")) {
    		submitOTP();
    	}
    }
    
    
    private void submitOTP() {
    	String entered = enterOTP.getValue();
    	
    	if (entered == null || entered.isEmpty()) {
    		Clients.alert("Please enter the OTP.");
    	} else if (entered.equals(generatedOTP)) {
    		 Executions.sendRedirect("tictactoe.zul");
    	} else {
    		Clients.alert("❌ Invalid OTP. Please try again. " + entered +", " + generatedOTP);
    		
    	}
		
	}



	private void generateOTP() {
        int otp = (int) (Math.random() * 9000) + 1000; // 4-digit OTP
        generatedOTP = String.valueOf(otp);
        
        list.add(generatedOTP);
        
        
        Clients.alert("Your OTP is: " + list.getFirst());
        System.out.println(list);
     
    	que.publish(new Event("changeOTP",null,null));
        
}
    
    
	@Listen("onClick = #submitButton")
    public void submit() {

    	que.publish(new Event("submit",null,null));
    }
	
}
