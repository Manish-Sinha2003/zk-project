package com.bg;

import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Page;
import org.zkoss.zk.ui.event.Event;
import org.zkoss.zk.ui.event.EventQueue;
import org.zkoss.zk.ui.event.EventQueues;
import org.zkoss.zk.ui.metainfo.ComponentInfo;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zkmax.ui.select.annotation.Subscribe;
import org.zkoss.zk.ui.util.Clients;
import org.zkoss.zul.*;
import org.zkoss.zul.theme.Themes;

public class ChatBoxComposer extends SelectorComposer<Window> {

    @Wire
    private Vbox inf;

    @Wire
    private Textbox uName, uSay;

    @Wire
    private Button sendBtn;
    
    
    @Override
    public ComponentInfo doBeforeCompose(Page page, Component parent, ComponentInfo compInfo) {

    	Themes.setTheme(Executions.getCurrent(), "breeze");
    	return super.doBeforeCompose(page, parent, compInfo);
        
        
    }


    @Subscribe(value = "chat", scope = EventQueues.APPLICATION)
    public void onMessageReceived(Event evt) {
        String msg = (String) evt.getData();

        String[] parts = msg.split(":", 2);
        String sender = parts[0].trim();
        String message = parts.length > 1 ? parts[1].trim() : msg;
        


        Hbox bubble = new Hbox();
        bubble.setWidth("100%");
        bubble.setStyle("margin:auto;");

        Label lbl = new Label(message);
        lbl.setMultiline(true);
        lbl.setSclass("chat-bubble");


        if (sender.equalsIgnoreCase(uName.getValue())) {

            bubble.setPack("end");

        } else {
    
            bubble.setPack("start");

        }

        bubble.appendChild(lbl);
        inf.appendChild(bubble);

    
        if (!sender.equalsIgnoreCase(uName.getValue())) {
            Clients.showNotification("💬 " + sender + ": " + message,
                    Clients.NOTIFICATION_TYPE_INFO, null, "top_right", 3000);
        }

    }

    @Listen("onClick=#sendBtn")
    public void sendMessage() {
        String name = uName.getValue().trim();
        String message = uSay.getValue().trim();
        if (name.isEmpty() || message.isEmpty()) {
            Clients.showNotification("Please enter name and message!");
            return;
        }

        String text = name + " : " + message;
        EventQueue<Event> q = EventQueues.lookup("chat", EventQueues.APPLICATION, true);
        Event e = new Event("onChat", null, text);
        q.publish(e);

        uSay.setValue("");
    }
}
