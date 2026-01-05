//package com.info;
//
//import org.zkoss.zk.ui.Session;
//import org.zkoss.zk.ui.select.SelectorComposer;
//import org.zkoss.zk.ui.util.Clients;
//import org.zkoss.zul.Window;
//
//import com.mysql.cj.protocol.Message;
//import com.sun.net.httpserver.Authenticator;
//import com.sun.net.httpserver.HttpExchange;
//
//import javax.mail.*;
//import javax.mail.internet.*;
//
//import java.net.PasswordAuthentication;
//import java.util.Properties;
//
//public class SendMailComposer extends SelectorComposer<Window> {
//
//    public void sendEmail() {
//        try {
//            // SMTP settings
//            Properties props = new Properties();
//            props.put("mail.smtp.host", "smtp.gmail.com");
//            props.put("mail.smtp.port", "587");
//            props.put("mail.smtp.auth", "true");
//            props.put("mail.smtp.starttls.enable", "true");
//
//            // Authentication
//            Session session = Session.getInstance(props, new Authenticator() {
//                protected PasswordAuthentication getPasswordAuthentication() {
//                    return new PasswordAuthentication("your@gmail.com", "your_app_password");
//                }
//
//				@Override
//				public Result authenticate(HttpExchange exch) {
//					// TODO Auto-generated method stub
//					return null;
//				}
//            });
//
//            // Email content
//            Message msg = new MimeMessage(session);
//            msg.setFrom(new InternetAddress("your@gmail.com"));
//            msg.setRecipients(Message.RecipientType.TO,
//            InternetAddress.parse("someone@example.com"));
//            msg.setSubject("Test Email from ZK");
//            msg.setText("Hello! This is a basic SMTP test email from a ZK app.");
//
//            // Send email
//            Transport.send(msg);
//
//            Clients.showNotification("Email sent successfully!");
//        } catch (Exception e) {
//            e.printStackTrace();
//            Clients.showNotification("Error: " + e.getMessage());
//        }
//    }
//}
