package bank.management.system;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

import javax.swing.*;

public class Deposit extends JFrame implements ActionListener{
	
	String pin;
	
	TextField textfield;
	
	JButton b1,b2;
	

	Deposit(String pin){
		this.pin=pin;
		
		ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("Icons/atm2.png"));
		Image i2=i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
		ImageIcon i3=new ImageIcon(i2);
		JLabel l3=new JLabel(i3);
		l3.setBounds(0,0,1550,830);
		add(l3);
		
		JLabel label1=new JLabel("ENTER AMOUNT YOU WANT TO DEPOSIT");
		label1.setForeground(Color.blue);
		label1.setFont(new Font("Raleway",Font.BOLD,16));
		label1.setBounds(460,180,400,35);
	    l3.add(label1);
	    
	    textfield=new TextField();
	    textfield.setBounds(460,230,320,25);
	    textfield.setFont(new Font("Raleway",Font.BOLD,22));
	    textfield.setForeground(Color.BLACK);
	    textfield.setBackground(Color.GREEN);
	    l3.add(textfield);
	    
	    b1=new JButton("DEPOSIT");
	    b1.setBounds(700,362,150,35);
	    b1.setBackground(Color.green);
	    b1.setForeground(Color.BLACK);
	    b1.addActionListener(this);
	    l3.add(b1);
	    
	    b2=new JButton("BACK");
	    b2.setBounds(700,400,150,35);
        b2.setBackground(Color.GRAY);
        b2.setForeground(Color.CYAN);
        b2.addActionListener(this);
        l3.add(b2);
		
		
       
		setLayout(null);
		setSize(2550,1000);
		setLocation(0,0);
		setVisible(true);
		
	}
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		try {
		String amount=textfield.getText();
		Date date = new Date();
		if(e.getSource()==b1){
			if(textfield.getText().isEmpty()) {
				JOptionPane.showMessageDialog(null,"please enter the amount you want to deposit ");
				
			}else {
				Conn c=new Conn();
				c.statement.executeUpdate("insert into bank values('"+pin+"','"+date+"','Deposit','"+amount+"')");
				JOptionPane.showMessageDialog(null,"Rs,"+amount+"Deposit Successfully");
				setVisible(false);
				new Main_Class(pin);
			}
		}else if(e.getSource()==b2){
			setVisible(false);
			new Main_Class(pin);
			
		}
		
		
	}catch(Exception E) {
		E.printStackTrace();
	}
	}
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Deposit("");
		

	}


	

}
