package Bankmanagement;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignupTwo extends JFrame implements ActionListener{
	JTextField pan,adhaar;
	JButton next;
	JRadioButton syes,sno,eyes,eno;
	String formno;
	
	JComboBox religion,Category,Income,occupation,education;
	
	SignupTwo(String formno){
		this.formno=formno;
		
		setLayout(null);
		
		setTitle("NEW ACCOUNT FORM-PAGE 2");
		
		JLabel additionalDetails = new JLabel("Page 2: Additional Details");
		additionalDetails.setFont(new Font("Raleway",Font.BOLD, 22));
		additionalDetails.setBounds(290,80,400,30);
		add(additionalDetails);
		
		JLabel name = new JLabel("Religion:");
		name.setFont(new Font("Raleway",Font.BOLD, 20));
		name.setBounds(100,140,100,30);
		add(name);
		
		String ValReligion[]= {"Hindu","Muslim","Sikh","Chistian","other"};
		 religion = new JComboBox(ValReligion);
		religion.setBounds(300,140,400,30);
		religion.setBackground(Color.WHITE);
		add(religion);

		JLabel fname = new JLabel("Category:");
		fname.setFont(new Font("Raleway",Font.BOLD, 20));
		fname.setBounds(100,190,200,30);
		add(fname);
		
		String valcategory[]= {"General","OBC","ST","other"};
		 Category = new JComboBox(valcategory);
		Category.setBounds(300,190,400,30);
		Category.setBackground(Color.WHITE);
		add(Category);
		
		
		JLabel dob = new JLabel("Income:");
	    dob.setFont(new Font("Raleway",Font.BOLD, 20));
	    dob.setBounds(100,240,200,30);
		add (dob);
		
		String incomecategory[]= {"NULL","<1,50,000","<2,50,000","<5,00,000","upto 10,00,000"};
		Income = new JComboBox(incomecategory);
		Income.setBounds(300,240,400,30);
		Income.setBackground(Color.WHITE);
		add(Income);
		
		
		JLabel gender= new JLabel("Educational:");
	    gender.setFont(new Font("Raleway",Font.BOLD, 20));
	    gender.setBounds(100,290,200,30);
		add (gender);
		
		JLabel email = new JLabel("Qualification:");
	    email.setFont(new Font("Raleway",Font.BOLD, 20));
	    email.setBounds(100,315,200,30);
		add (email);
		
		String Educationvalues[]= {"Not-Graduate","Graduate","Post-Graduate","others"};
		 education = new JComboBox(Educationvalues);
		education.setBounds(300,315,400,30);
		education.setBackground(Color.WHITE);
		add(education);
		
		JLabel marital= new JLabel("Occupation:");
		marital.setFont(new Font("Raleway",Font.BOLD, 20));
	    marital.setBounds(100,390,200,30);
		add (marital);
		
		String occupationalvalues[]= {"Employee","Self-Employed","Business","Student","Retired","others"};
	   occupation = new JComboBox(occupationalvalues);
		occupation.setBounds(300,390,400,30);
		occupation.setBackground(Color.WHITE);
		add(occupation);
		
	   
		
	   
		
		
		JLabel address= new JLabel("PAN Number:");
	    address.setFont(new Font("Raleway",Font.BOLD, 20));
	    address.setBounds(100,440,200,30);
		add (address);
		
		pan=new JTextField();
		pan.setFont(new Font("Raleway",Font.BOLD,14));
		pan.setBounds(300,440,400,30);
		add(pan);
		
		
		
		JLabel city= new JLabel("Adhaar Number:");
		city.setFont(new Font("Raleway",Font.BOLD, 20));
		city.setBounds(100,490,200,30);
		add (city);
		
		adhaar=new JTextField();
		adhaar.setFont(new Font("Raleway",Font.BOLD,14));
		adhaar.setBounds(300,490,400,30);
		add(adhaar);
		
		JLabel State= new JLabel("Senior Citizen:");
		State.setFont(new Font("Raleway",Font.BOLD, 20));
		State.setBounds(100,540,200,30);
		add (State);
		
		syes=new JRadioButton("yes");
		syes.setBounds(300,540,100,30);
		syes.setBackground(Color.WHITE);
		add(syes);
		
		sno=new JRadioButton("No");
		sno.setBounds(400,540,100,30);
		sno.setBackground(Color.WHITE);
		add(sno);
		
		ButtonGroup maritalgroup=new ButtonGroup();
		maritalgroup.add(syes);
		maritalgroup.add(sno);
		
		
	    
		
		
		JLabel pincode= new JLabel("Existing Account:");
		pincode.setFont(new Font("Raleway",Font.BOLD, 20));
		pincode.setBounds(100,590,200,30);
		add (pincode);
		
		eyes=new JRadioButton("yes");
		eyes.setBounds(300,590,100,30);
		eyes.setBackground(Color.WHITE);
		add(eyes);
		
		eno=new JRadioButton("No");
		eno.setBounds(400,590,100,30);
		eno.setBackground(Color.WHITE);
		add(eno);
		
		ButtonGroup emaritalgroup=new ButtonGroup();
		emaritalgroup.add(eyes);
		emaritalgroup.add(eno);
		
		
		
		
	    next = new JButton("Next");
		next.setBackground(Color.BLACK);
		next.setForeground(Color.WHITE);
		next.setFont(new Font("Raleway",Font.BOLD,14));
		next.setBounds(620,660,80,30);
		next.addActionListener(this);
		add(next);
		
		getContentPane().setBackground(Color.WHITE);
		setSize(850,800);
		setLocation(350,10);
		setVisible(true); 
		
		
	}
	public void actionPerformed(ActionEvent ae) { //value extract 
		String sreligion=(String)religion.getSelectedItem(); //setText
		String sCategory=(String) Category.getSelectedItem();
		String sIncome=(String) Income.getSelectedItem();
		String seducation=(String) education.getSelectedItem();
		String soccupation=(String) occupation.getSelectedItem();
		String seniorcitizen=null;
		if(syes.isSelected()) {
			seniorcitizen="yes";
		}else if(sno.isSelected()) {
			seniorcitizen="no";
		}
		String existingaccount=null;
		if(eyes.isSelected()) {
		 existingaccount="yes";
			
		}else if (eno.isSelected()) {
			existingaccount="No";
		}
		String span=pan.getText();
		String sadhaar=adhaar.getText();
		
		try {
				conn c= new conn();
				String query = "insert into Signuptwo values('" + formno + "','" + sreligion + "','" + sCategory + "','" + sIncome + "','" + seducation+ "','" + soccupation + "','" +span + "','" + sadhaar + "','" + existingaccount+ "','" + seniorcitizen + "')";
				c.s.executeUpdate(query);
				
				setVisible(false);
				new SignupThree(formno);
			
		}catch(Exception e) {
			System.out.println(e);
		}
		
	}
	

	public static void main(String[] args) {
		new SignupTwo("");

	}

}
