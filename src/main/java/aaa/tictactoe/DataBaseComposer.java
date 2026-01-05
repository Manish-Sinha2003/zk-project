package aaa.tictactoe;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zul.Button;

import org.zkoss.zul.Textbox;
import org.zkoss.zul.Window;
import org.zkoss.zul.Messagebox;

public class DataBaseComposer extends SelectorComposer<Window> {

    @Wire
    private Textbox tUserName;

    @Wire
    private Textbox tPassword;

    @Wire
    private Button loginButton;
    
    @Wire
    private Button resetButton;
    
    @Wire
    private Textbox sUserName;
    
    @Wire
    private Textbox sPassword;
    
    @Wire
    private Textbox sConfirmPassword;
    
    @Wire
    private Button signupButton;
    
    @Wire
    private Button signupResetButton;
    
    Connection con=null;
  
    @Listen("onClick = #loginButton")
    public void checkSignin() {

        try {
        	Class.forName("com.mysql.cj.jdbc.Driver");
        	con = DriverManager.getConnection(
        			"jdbc:mysql://localhost:3306/UserAuthDB",
        			"root",
        			"root123"
        			);
        	
            PreparedStatement st = con.prepareStatement(
                "SELECT * FROM users WHERE username = ? AND password = ?"
            );
            st.setString(1, tUserName.getValue());
            
            String password=encrypted(tPassword.getValue());
            
            st.setString(2, password);
            
            
            
            ResultSet rs = st.executeQuery();
            
			System.out.println(tUserName.getValue());
			System.out.println(password);
            if (rs.next()) {
                Executions.sendRedirect("tictactoe.zul");
            } else {
                alert("Login Unsuccessful");
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            Messagebox.show("Error: " + e.getMessage());
        }
    }
    
    @Listen("onClick = #resetButton")
    public void reset(){
      	tUserName.setValue("");
      	tPassword.setValue("");
       }
    
    @Listen("onClick = #signupResetButton")
    public void singUpReset(){
      	sUserName.setValue("");
      	sPassword.setValue("");
      	sConfirmPassword.setValue("");
       }
    
    @Listen("onClick = #signupButton")
    public void checkSignUp() {
    	
    	if(!sPassword.getValue().equals(sConfirmPassword.getValue())) {
    		alert("Un-Matched Password!!!");
    		return;
    	}
    	
    	if(sUserName.getValue().equals("")) {
    		alert("Enter the UserName!!!");
    		return;
    	}
    	

    	if(sPassword.getValue().equals("")) {
    		alert("Password Field Should Not Be Enpty!!!");
    		return;
    	}

        try {
        	Class.forName("com.mysql.cj.jdbc.Driver");
        	con = DriverManager.getConnection(
        			"jdbc:mysql://localhost:3306/UserAuthDB",
        			"root",
        			"root123"
        			);
        	
            PreparedStatement st = con.prepareStatement(
                "insert into users(username,password) values(?,?)"
            );
            st.setString(1, sUserName.getValue());
            String password=encrypted(sPassword.getValue());
       
            st.setString(2, password);
           
            int result=st.executeUpdate();
            if(result>0)
            alert("Account Created!!!!");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            Messagebox.show("Error: " + e.getMessage());
        }
    }
    
    String encrypted(String sPassword) throws NoSuchAlgorithmException {
    	 
    	System.out.println("Input password"+ sPassword);
    	
    	MessageDigest md=MessageDigest.getInstance("MD5");
        
        md.update(sPassword.getBytes());
        
        byte[] token=md.digest();
        
        StringBuffer sb=new StringBuffer();
        
        for(int i=0;i<token.length;i++) {
        	sb.append(Integer.toHexString(0xFF & token[i]));
        }
        
        return sb.toString();
    }
    
}
