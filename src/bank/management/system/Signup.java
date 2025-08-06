package bank.management.system;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.*;

import com.toedter.calendar.JDateChooser;

public class Signup extends JFrame implements ActionListener{
	
	JRadioButton r1,r2,m1,m2,m3;
	JButton next;
	
	JDateChooser dateChooser;
	
	JTextField textName , textFname,textEmail,textMarried,textAdd,textCity,textPin,textState;
	
	Random ran=new Random();
	
	long first4=(ran.nextLong()%900L)+1000L;
	
	String first=" "+Math.abs(first4);
	
	
	Signup(){
		
		super("APPLICATION FORM");
		
		ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("Icons/bank.png"));
		Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
		ImageIcon i3=new ImageIcon(i2);
		JLabel image=new JLabel(i3);
		image.setBounds(25,10,100,100);
		add(image);
		
		
		JLabel label1=new JLabel("APPLICATION FORM NO:"+first);
		label1.setBounds(160,20,600,40);
		label1.setFont(new Font("Raleway",Font.BOLD,38));
		add(label1);
		
		
		JLabel label2=new JLabel("Page 1");
		label2.setFont(new Font("Ralway",Font.BOLD,22));
		label2.setBounds(330,70,600,30);
		add(label2);
		
		
		JLabel label3=new JLabel("PERSONAL DETAILES");
		label3.setFont(new Font("Ralway",Font.BOLD,22));
		label3.setBounds(280,100,600,30);
		add(label3);
		
		
		JLabel labelName=new JLabel("NAME:");
		labelName.setFont(new Font("Ralway",Font.BOLD,20));
		labelName.setBounds(100,120,100,100);
		add(labelName);
		
		textName=new JTextField();
		textName.setFont(new Font("Ralway",Font.BOLD,14));
		textName.setBounds(290,150,400,30);
		add(textName);
		
		
		
		JLabel labelfName=new JLabel("FATHER NAME:");
		labelfName.setFont(new Font("Ralway",Font.BOLD,20));
		labelfName.setBounds(100,180,180,100);
		add(labelfName);
		
		
		textFname=new JTextField();
		textFname.setFont(new Font("Ralway",Font.BOLD,14));
		textFname.setBounds(290,220,400,30);
		add(textFname);
		
		
		JLabel DOB=new JLabel("DATE OF BIRTH:");
		DOB.setFont(new Font("Ralway",Font.BOLD,20));
		DOB.setBounds(100,250,180,100);
		add(DOB);
		
		
		dateChooser =new JDateChooser();
		dateChooser.setForeground(new Color(105,105,105,105));
		dateChooser.setBounds(290,290,400,30);
		add(dateChooser);
		
		
		JLabel labelg=new JLabel("GENDER:");
		labelg.setFont(new Font("Raleway",Font.BOLD,20));
		labelg.setBounds(100,350,200,30);
		add(labelg);
		
		
		
		r1=new JRadioButton("MALE");
		r1.setFont(new Font("Raleway",Font.BOLD,14));
		r1.setBounds(290,350,80,30);
		add(r1);
		
		
		r2=new JRadioButton("FEMALE");
		r2.setFont(new Font("Raleway",Font.BOLD,14));
		r2.setBounds(400,350,100,30);
		add(r2);
		
		
		ButtonGroup buttongroup=new ButtonGroup();
		buttongroup.add(r1);
		buttongroup.add(r2);
		
		JLabel labelEmail=new JLabel("EMAIL ADDRESS:");
		labelEmail.setFont(new Font("raleway",Font.BOLD,20));
		labelEmail.setBounds(100,400,200,30);
		add(labelEmail);
		
		textEmail=new JTextField();
		textEmail.setFont(new Font("Ralway",Font.BOLD,14));
		textEmail.setBounds(290,400,400,30);
		add(textEmail);
		
		
		JLabel labelMs=new JLabel("MARRIED STATUS:");
		labelMs.setFont(new Font("raleway",Font.BOLD,20));
		labelMs.setBounds(100,470,200,30);
		add(labelMs);
	
		m1=new JRadioButton("MARRIED");
		m1.setFont(new Font("Ralway",Font.BOLD,14));
		m1.setBounds(290,470,100,30);
		add(m1);
		
		m2=new JRadioButton("UNMARRIED");
		m2.setFont(new Font("Ralway",Font.BOLD,14));
		m2.setBounds(400,470,120,30);
		add(m2);
		
		m3=new JRadioButton("OTHER");
		m3.setFont(new Font("ralway",Font.BOLD,14));
		m3.setBounds(530,470,100,30);
		add(m3);
		
		ButtonGroup buttongroup1=new ButtonGroup();
	    buttongroup1.add(m1);
		buttongroup1.add(m2);
		buttongroup1.add(m3);
		
		JLabel labeladdress=new JLabel("ADDRESS:");
		labeladdress.setFont(new Font("Raleway",Font.BOLD,20));
		labeladdress.setBounds(100,520,200,30);
		add(labeladdress);
		
		textAdd=new JTextField();
		textAdd.setFont(new Font("Raleway",Font.BOLD,20));
		textAdd.setBounds(290,520,400,30);
		add(textAdd);
		
		JLabel labelcity=new JLabel("CITY:");
		labelcity.setFont(new Font("Raleway",Font.BOLD,20));
		labelcity.setBounds(100,570,200,30);
		add(labelcity);
		
		textCity=new JTextField();
		textCity.setFont(new Font("Raleway",Font.BOLD,20));
		textCity.setBounds(290,570,400,30);
		add(textCity);
		
		JLabel labelpin=new JLabel("PINCODE:");
		labelpin.setFont(new Font("raleway",Font.BOLD,20));
		labelpin.setBounds(100,600,200,30);
		add(labelpin);
		
		textPin=new JTextField();
		textPin.setFont(new Font("Raleway",Font.BOLD,20));
		textPin.setBounds(290,610,400,30);
		add(textPin);
		
		JLabel labelstate=new JLabel("STATE");
		labelstate.setFont(new Font("Raleway",Font.BOLD,20));
		labelstate.setBounds(100,650,200,30);
		add(labelstate);
		
		textState=new JTextField();
		textState.setFont(new Font("Raleway",Font.BOLD,20));
		textState.setBounds(290,650,400,30);
		add(textState);
		
		next=new JButton("NEXT");
		next.setFont(new Font("raleway",Font.BOLD,20));
		next.setBackground(Color.BLACK);
		next.setForeground(Color.WHITE);
		next.setBounds(550,700,140,30);
		next.addActionListener(this);
		add(next);
		
		
		getContentPane().setBackground(new Color(222,255,228));
		setLayout(null);
		setSize(850,800);
		setLocation(360,40);
		setVisible(true);
		
	}
	

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		String formno=first;
		String name=textName.getText();
		String fname=textFname.getText();
		String dob=((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
		String gender=null;
		
		if(r1.isSelected()) {
			gender="male";
			
		}else if(r2.isSelected()) {
			gender="Female";
		}
		String email=textEmail.getText();
		String marital=null;
		if(m1.isSelected()) {
			marital="Married";
		}else if(m2.isSelected()) {
			marital="Unmarried";
		}else if(m3.isSelected()) {
			marital="Other";
		}
		
		String address=textAdd.getText();
		String city=textCity.getText();
		String pincode=textPin.getText();
		String state=textState.getText();
		
		try {
			
			if(textName.getText().trim().isEmpty()){
			    JOptionPane.showMessageDialog(null,"FILL ALL THE FIELDS");
			
			}else {
				Conn con1=new Conn();
				String q=" insert into signup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+marital+"','"+address+"','"+city+"','"+pincode+"','"+state+"')";
				con1.statement.executeUpdate(q);
				new Signup2(formno);
				setVisible(false);
			}
			
		}catch(Exception E) {
			E.printStackTrace();
		}
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Signup();

	}

}
