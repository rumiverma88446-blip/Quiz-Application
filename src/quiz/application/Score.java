package quiz.application;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Score extends JFrame implements ActionListener
{
    JLabel image,qno ,heading,lblscore;
	Score(String name,int score) 
	{
		setBounds(400,150,750,550);
		getContentPane().setBackground(Color.WHITE);
	    setLayout(null);
	    
	    ImageIcon i1=new ImageIcon("icons/score.png");
	    Image i2=i1.getImage().getScaledInstance(300, 250,Image.SCALE_DEFAULT);
	    ImageIcon i3= new ImageIcon(i2);
		image= new JLabel(i3);
		image.setBounds(0,200,300,250);
		add(image);
		
		
		qno =new JLabel();
		qno.setBounds(100,400,50,30);
		qno.setFont(new Font("Tahoma",Font.PLAIN,28));
		add(qno);
		
		heading=new JLabel("Thank You "+name+ " for playing Simle Minds");
		heading.setBounds(45,30,700,30);
		heading.setFont(new Font("Tahoma",Font.PLAIN,26));
		heading.setForeground(Color.CYAN);
		add(heading);
		
		lblscore=new JLabel("Your score is " + score);
		lblscore.setBounds(350,200,300,30);
		lblscore.setFont(new Font("Tahoma",Font.PLAIN,26));
		lblscore.setForeground(Color.CYAN);
		add(lblscore);
		
		JButton submit=new JButton("Play Again");
        submit.setBounds(400,270,120,30);
        submit.setBackground(Color.cyan);
        submit.setForeground(Color.WHITE);
        submit.setFont(new Font("Tahoma",Font.PLAIN,18));
        submit.addActionListener(this);
        add(submit);

		
		
		setVisible(true);
		
	}
	public void actionPerformed(ActionEvent ae)
	{
		setVisible(false);
		new Login();
	}

 public static void main(String [] args)
 {
	 new Score("User",0);
 }
}
