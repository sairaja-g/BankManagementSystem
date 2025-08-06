package bank.management.system;

import java.sql.*;
import java.awt.event.*;
import java.awt.*;
import javax.swing.*;
public class BalanceEnquiry extends JFrame implements ActionListener{
	
	String pin;
	
	 JButton b1,b2;
	
	BalanceEnquiry(String pin){
		this.pin=pin;
		
		ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("Icons/atm2.png"));
		Image i2=i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
		ImageIcon i3=new ImageIcon(i2);
		JLabel l3=new JLabel(i3);
		l3.setBounds(0,0,1550,830);
		add(l3);
		
		JLabel label1=new JLabel("Your current balance is Rs");
		label1.setForeground(Color.blue);
		label1.setFont(new Font("Raleway",Font.BOLD,16));
		label1.setBounds(430,180,700,35);
	    l3.add(label1);
	    
	    JLabel label2=new JLabel();
		label2.setForeground(Color.blue);
		label2.setFont(new Font("Raleway",Font.BOLD,16));
		label2.setBounds(430,220,400,35);
	    l3.add(label2);
	    
	    b1=new JButton("BACK");
	    b1.setBounds(700,406,150,35);
	    b1.setBackground(Color.green);
	    b1.setForeground(Color.BLACK);
	    b1.addActionListener(this);
	    l3.add(b1);
	    
	    int balance=0;
	    try {
	    	Conn c=new Conn();
	    	ResultSet resultSet=c.statement.executeQuery("Select * from bank where pin='"+pin+"'");
	    	while(resultSet.next()) {
	    	if(resultSet.getString("type").equals("Deposit")) {
				balance+=Integer.parseInt(resultSet.getString("amount"));
			}else {
			 balance=Integer.parseInt(resultSet.getString("amount"));
				}
	    	}
	    }catch(Exception e) {
	    	e.printStackTrace();
	    }
	    
	    label2.setText(""+balance);
		
		
		
		setLayout(null);
		setSize(2550,1000);
		setLocation(0,0);
		setVisible(true);
	}
	
	public void actionPerformed(ActionEvent e) {
		setVisible(false);
		new Main_Class(pin);
		
		
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new BalanceEnquiry("");

	}

	

}
