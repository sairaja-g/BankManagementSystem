package bank.management.system;


import java.awt.event.*;

import java.awt.*;

import javax.swing.*;
public class Main_Class extends JFrame implements ActionListener{
	
	JButton b1,b2,b3,b4,b5,b6,b7;
	
	String pin;
	
	

	Main_Class(String pin){
		
		this.pin=pin;
		
		ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("Icons/atm2.png"));
		Image i2=i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
		ImageIcon i3=new ImageIcon(i2);
		JLabel l3=new JLabel(i3);
		l3.setBounds(0,0,1550,830);
		add(l3);
		
		JLabel label=new JLabel("Please select your Transaction");
		label.setFont(new Font("System",Font.BOLD,28));
		label.setBounds(450,200,500,25);
		label.setForeground(Color.GREEN);
		l3.add(label);
		
		b1=new JButton("DEPOSIT");
		b1.setFont(new Font("Raleway",Font.BOLD,18));
		b1.setBounds(430,275,150,25);
		b1.setForeground(Color.WHITE);
		b1.setBackground(Color.blue);
		b1.addActionListener(this);
		l3.add(b1);
		
		b2=new JButton("CASH WITHDRAWAL");
		b2.setFont(new Font("Raleway",Font.BOLD,18));
		b2.setBounds(625,275,220,25);
		b2.setForeground(Color.WHITE);
		b2.setBackground(Color.blue);
		b2.addActionListener(this);
		l3.add(b2);
		
		b3=new JButton("FAST CASH");
		b3.setFont(new Font("Raleway",Font.BOLD,18));
		b3.setBounds(430,320,150,25);
		b3.setForeground(Color.WHITE);
		b3.setBackground(Color.blue);
		b3.addActionListener(this);
		l3.add(b3);
		
		b4=new JButton("MINI STATEMENT");
		b4.setFont(new Font("Raleway",Font.BOLD,18));
		b4.setBounds(625,320,220,25);
		b4.setForeground(Color.WHITE);
		b4.setBackground(Color.blue);
		b4.addActionListener(this);
		l3.add(b4);
		
		b5=new JButton("PIN CHANGE");
		b5.setFont(new Font("Raleway",Font.BOLD,18));
		b5.setBounds(430,370,150,25);
		b5.setForeground(Color.WHITE);
		b5.setBackground(Color.blue);
		b5.addActionListener(this);
		l3.add(b5);
		
		b6=new JButton("BALANCE ENQUIRY");
		b6.setFont(new Font("Raleway",Font.BOLD,18));
		b6.setBounds(625,370,220,25);
		b6.setForeground(Color.WHITE);
		b6.setBackground(Color.blue);
		b6.addActionListener(this);
		l3.add(b6);
		
		b7=new JButton("EXIT");
		b7.setFont(new Font("Raleway",Font.BOLD,18));
		b7.setBounds(625,415,220,25);
		b7.setForeground(Color.WHITE);
		b7.setBackground(Color.blue);
		b7.addActionListener(this);
		l3.add(b7);
		
		setLayout(null);
		setSize(1550,1080);
		setLocation(0,0);
		setVisible(true);
		
		
		
	}
	
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==b1){
			new Deposit(pin);
			setVisible(false);
			
		}else if(e.getSource()==b7) {
			System.exit(0);
		}else if(e.getSource()==b2) {
			new Withdrawl(pin);
			setVisible(false);
		}else if(e.getSource()==b6) {
			new BalanceEnquiry(pin);
			setVisible(false);
		}else if(e.getSource()==b3) {
			new FastCash(pin);
			setVisible(false);
		}else if(e.getSource()==b5) {
			new Pin(pin);
			setVisible(false);
		}else if(e.getSource()==b4) {
			new Mini(pin);
			setVisible(false);
		}
	}
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Main_Class("");

	}

	

}
