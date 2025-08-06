package bank.management.system;

import java.awt.*;

import java.awt.event.ActionListener;
import java.util.Random;
import java.awt.event.*;
import javax.swing.*;

public class Signup3 extends JFrame implements ActionListener {
	

	JRadioButton r1,r2,r3,r4;
	
	JCheckBox c1,c2,c3,c4,c5,c6,c7;
	
	JButton s,c;
	
	String formno;
	
	Signup3(String formno){
		
		this.formno=formno;
	
		ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("Icons/bank.png"));
		Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
		ImageIcon i3=new ImageIcon(i2);
		JLabel image=new JLabel(i3);
		image.setBounds(150,5,100,100);
		add(image);
		
		JLabel l1=new JLabel("PAGE 3:");
		l1.setFont(new Font("Raleway",Font.BOLD,22));
		l1.setBounds(280,40,400,40);
		add(l1);
		
		JLabel l2=new JLabel("ACCOUNT DETAILES");
		l2.setFont(new Font("Raleway",Font.BOLD,22));
		l2.setBounds(280,70,400,40);
		add(l2);
		
		JLabel l3=new JLabel("ACCOUNT TYPE:");
		l3.setFont(new Font("Raleway",Font.BOLD,18));
		l3.setBounds(100,140,290,30);
		add(l3);
		
		r1=new JRadioButton("SAVING ACCOUNT");
		r1.setFont(new Font("Raleway",Font.BOLD,16));
		r1.setBounds(100,180,290,30);
		r1.setBackground(Color.WHITE);
		add(r1);
		
		r2=new JRadioButton("FIXED DEPOSIT ACCOUNT");
		r2.setFont(new Font("raleway",Font.BOLD,16));
		r2.setBackground(Color.WHITE);
		r2.setBounds(400,180,290,30);
		add(r2);
		
		r3=new JRadioButton("CURRENT ACCOUNT");
		r3.setFont(new Font("Raleway",Font.BOLD,16));
		r3.setBackground(Color.WHITE);
		r3.setBounds(100,230,290,30);
		add(r3);
		
		r4=new JRadioButton("RECURRING DEPOSIT ACCOUNT");
		r4.setFont(new Font("Raleway",Font.BOLD,16));
		r4.setBackground(Color.WHITE);
		r4.setBounds(400,230,290,30);
		add(r4);
		
		ButtonGroup buttongroup=new ButtonGroup();
		buttongroup.add(r1);
		buttongroup.add(r2);
		buttongroup.add(r3);
		buttongroup.add(r4);
		
		JLabel l4=new JLabel("CARD NUMBER:");
		l4.setFont(new Font("Raleway",Font.BOLD,16));
		l4.setBounds(100,300,290,30);
		add(l4);
		
		JLabel l5=new JLabel("(YOUR 16-DIGIT CARD NUMBER)");
		l5.setFont(new Font("Raleway",Font.BOLD,16));
		l5.setBounds(100,330,350,30);
		add(l5);
		
		JLabel l6=new JLabel("xxxx-xxxx-xxxx-4841");
		l6.setFont(new Font("Raleway",Font.BOLD,16));
		l6.setBounds(390,300,400,30);
		add(l6);
		
		JLabel l7=new JLabel("it would appear on atm cardcheque book and statement");
		l7.setFont(new Font("Raleway",Font.BOLD,14));
		l7.setBounds(390,330,600,30);
		add(l7);
		
		JLabel l8=new JLabel("PIN:");
		l8.setFont(new Font("Raleway",Font.BOLD,16));
		l8.setBounds(100,390,60,30);
		add(l8);
		
		JLabel l9=new JLabel("xxxx");
		l9.setFont(new Font("Raleway",Font.BOLD,16));
		l9.setBounds(390,390,60,30);
		add(l9);
		
		JLabel l10=new JLabel("(4-digit Password)");
		l10.setFont(new Font("Raleway",Font.BOLD,16));
		l10.setBounds(100,420,200,30);
		add(l10);
		
		JLabel l11=new JLabel("SERVICE REQUIRED:");
		l11.setFont(new Font("Raleway",Font.BOLD,16));
		l11.setBounds(100,470,200,30);
		add(l11);
		
		c1=new JCheckBox("ATM CARD");
		c1.setFont(new Font("Raleway",Font.BOLD,14));
		c1.setForeground(Color.BLACK);
		c1.setBounds(100,500,200,30);
		add(c1);
		
		c2=new JCheckBox("INTERNET BANKING");
		c2.setFont(new Font("Raleway",Font.BOLD,14));
		c2.setForeground(Color.BLACK);
		c2.setBounds(400,500,200,30);
		add(c2);
		
		c3=new JCheckBox("MOBILE BANKING");
		c3.setFont(new Font("Raleway",Font.BOLD,14));
		c3.setForeground(Color.BLACK);
		c3.setBounds(100,550,200,30);
		add(c3);
		
		c4=new JCheckBox("EMAIL ALERTS");
		c4.setFont(new Font("Raleway",Font.BOLD,14));
		c4.setForeground(Color.BLACK);
		c4.setBounds(400,550,200,30);
		add(c4);
		
		c5=new JCheckBox("CHANGE BOOK");
		c5.setFont(new Font("Raleway",Font.BOLD,14));
		c5.setForeground(Color.BLACK);
		c5.setBounds(100,600,200,30);
		add(c5);
		
		c6=new JCheckBox("E-STATEMENT");
		c6.setFont(new Font("Raleway",Font.BOLD,14));
		c6.setForeground(Color.BLACK);
		c6.setBounds(400,600,200,30);
		add(c6);
		
		c7=new JCheckBox("I here by declares that above entered detailes correct to the best of my knowledge");
		c7.setFont(new Font("Raleway",Font.BOLD,14));
		c7.setForeground(Color.BLACK);
		c7.setBounds(100,640,2000,30);
		add(c7);
		
		JLabel l12=new JLabel("FORM NO:");
		l12.setFont(new Font("Raleway",Font.BOLD,14));
		l12.setBounds(700,10,100,30);
		add(l12);
		
		JLabel l13=new JLabel(formno);
		l13.setFont(new Font("Raleway",Font.BOLD,14));
		l13.setBounds(790,10,100,30);
		add(l13);
		
		s=new JButton("SUBMIT");
		s.setFont(new Font("Raleway",Font.BOLD,16));
		s.setForeground(Color.WHITE);
		s.setBackground(Color.BLACK);
		s.setBounds(250,690,100,30);
		s.addActionListener(this);
		add(s);
		
		c=new JButton("CANCEL");
		c.setFont(new Font("Raleway",Font.BOLD,16));
		c.setForeground(Color.WHITE);
		c.setBackground(Color.BLACK);
		c.setBounds(400,690,100,30);
		c.addActionListener(this);
		add(c);
		
		
				
		getContentPane().setBackground(new Color(215,252,252));
		setSize(850,800);
		setLayout(null);
		setLocation(400,20);
		setVisible(true);
		
	}
	public void actionPerformed(ActionEvent e) {
		String atype=(" ");
		if(r1.isSelected()) {
			atype="SAVING ACCOUNT";
		}else if(r2.isSelected()) {
			atype="FIXED DEPOSIT ACCOUNT";
		}else if(r3.isSelected()) {
			atype="CURRENT ACCOUNT";
		}else if(r4.isSelected()) {
			atype="RECURRING DEPOSIT ACCOUNT";
		}
		Random ran=new Random();
		long first7=(ran.nextLong()%90000000L)+1409963000000000L;
		String cardno=""+Math.abs(first7);
		
		long first3=(ran.nextLong()%9000L)+1000L;
		String pin=""+Math.abs(first3);
		
		String fac="";
		if(c1.isSelected()) {
			fac=fac+"ATM CARD";
		}else if(c2.isSelected()) {
			fac=fac+"INTERNET BANKING";
		}else if(c3.isSelected()) {
			fac=fac+"MOBILE  BANKING";
		}else if(c4.isSelected()) {
			fac=fac+"EMAIL ALERTS";
		}else if(c5.isSelected()) {
			fac=fac+"CHECK BOOK";
		}else if(c6.isSelected()) {
			fac=fac+"E-STATEMENT";
		}
		
		try {
			if(e.getSource()==s) {
				if(atype.equals("")){
					JOptionPane.showMessageDialog(null,"Fill all the fields");
				}else {
					Conn c1=new Conn();
					String q1="insert into signupthree values('"+formno+"','"+atype+"','"+cardno+"','"+pin+"','"+fac+"')";
					String q2="insert into login values('"+formno+"','"+cardno+"','"+pin+"')";
					c1.statement.executeUpdate(q1);
					c1.statement.executeUpdate(q2);
					JOptionPane.showMessageDialog(null,"card number:"+cardno+"\n pin:"+pin);
					new Deposit(pin);
					setVisible(false);
				}
			}else if(e.getSource()==c){
				System.exit(0);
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
		new Signup3("");

	}


	
}
