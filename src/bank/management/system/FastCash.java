package bank.management.system;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import java.sql.*;

public class FastCash extends JFrame implements ActionListener {
	
	JButton b1,b2,b3,b4,b5,b6,b7;
	String pin;

	FastCash(String pin){
		this.pin=pin;
		
		ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("Icons/atm2.png"));
		Image i2=i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
		ImageIcon i3=new ImageIcon(i2);
		JLabel l3=new JLabel(i3);
		l3.setBounds(0,0,1550,830);
		add(l3);
		
		JLabel label=new JLabel("Select Withdrawl Amount");
		label.setFont(new Font("System",Font.BOLD,23));
		label.setBounds(450,200,500,25);
		label.setForeground(Color.GREEN);
		l3.add(label);
		
		b1=new JButton("Rs.100");
		b1.setFont(new Font("Raleway",Font.BOLD,18));
		b1.setBounds(430,275,150,30);
		b1.setForeground(Color.WHITE);
		b1.setBackground(Color.blue);
		b1.addActionListener(this);
		l3.add(b1);
		
		b2=new JButton("Rs.500");
		b2.setFont(new Font("Raleway",Font.BOLD,18));
		b2.setBounds(670,275,150,30);
		b2.setForeground(Color.WHITE);
		b2.setBackground(Color.blue);
		b2.addActionListener(this);
		l3.add(b2);
		
		b3=new JButton("Rs.1000");
		b3.setFont(new Font("Raleway",Font.BOLD,18));
		b3.setBounds(430,320,150,30);
		b3.setForeground(Color.WHITE);
		b3.setBackground(Color.blue);
		b3.addActionListener(this);
		l3.add(b3);
		
		b4=new JButton("Rs.2000");
		b4.setFont(new Font("Raleway",Font.BOLD,18));
		b4.setBounds(670,320,150,30);
		b4.setForeground(Color.WHITE);
		b4.setBackground(Color.blue);
		b4.addActionListener(this);
		l3.add(b4);
		
		b5=new JButton("Rs.5000");
		b5.setFont(new Font("Raleway",Font.BOLD,18));
		b5.setBounds(430,370,150,30);
		b5.setForeground(Color.WHITE);
		b5.setBackground(Color.blue);
		b5.addActionListener(this);
		l3.add(b5);
		
		b6=new JButton("Rs.10000");
		b6.setFont(new Font("Raleway",Font.BOLD,18));
		b6.setBounds(670,370,150,30);
		b6.setForeground(Color.WHITE);
		b6.setBackground(Color.blue);
		b6.addActionListener(this);
		l3.add(b6);
		
		b7=new JButton("BACK");
		b7.setFont(new Font("Raleway",Font.BOLD,18));
		b7.setBounds(670,415,150,30);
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
		
		if(e.getSource()==b7) {
			setVisible(false);
			new Main_Class(pin);
			
		}else {
			String amount=((JButton)e.getSource()).getText().substring(4);
			Conn c=new Conn();
			Date date=new Date();
			try {
				ResultSet resultSet=c.statement.executeQuery("select * from bank where pin='"+pin+"')");
				int balance=0;
				while(resultSet.next()) {
					if(resultSet.getString("type").equals("Deposit")) {
						balance+=Integer.parseInt(resultSet.getString("amount"));	
					}else {
						balance-=Integer.parseInt(resultSet.getString("amount"));
						
					}
				}
				
				if(e.getSource()!=b7&&balance<Integer.parseInt(amount)) {
					JOptionPane.showMessageDialog(null, "Insuffient balnace");
					return ;
				}
				
				c.statement.executeUpdate("insert into bank values('"+pin+"','"+date+"','withdrawl','"+amount+"')");
				JOptionPane.showMessageDialog(null, "Rs."+amount+" Debited Successfully");
			}catch(Exception E) {
				E.printStackTrace();
				
			}
			setVisible(false);
			new Main_Class(pin);
		}
		
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new FastCash("");

	}

	
	

}
