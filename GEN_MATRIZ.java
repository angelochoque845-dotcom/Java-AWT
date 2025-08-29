import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
class GEN_MATRIZ extends JFrame {
	JLabel l1;
	JTextField t1;
	JButton B1,B2,B3,B4;
	int n=0,sw=0;
	int ma[][];
	int i,j;
	public GEN_MATRIZ()
	{ super("MATRICES");
	    ma=new int[20][20];
	    
	    l1=new JLabel("ING.NUMERO");
	    t1=new JTextField(); 
		B1=new JButton("ACEPTAR");
		B2=new JButton("TRIANGULAR");
		B3=new JButton("IDENTIDAD");
		B4=new JButton("SALIR");
		add(l1);l1.setBounds(20,20,100,30);
		add(t1);t1.setBounds(120,20,50,30);
		add(B1); B1.setBounds(175,20,100,30);
		add(B2); B2.setBounds(280,20,80,30);
		add(B3); B3.setBounds(370,20,80,30);
		add(B4); B4.setBounds(460,20,80,30);
		B1.addActionListener(new ActionListener()
    	{
    		public void actionPerformed(ActionEvent e)
    		{ 
    		  n=Integer.parseInt(t1.getText());
    		  ma=new int [n][n];
    		}
    	}	
    	);
    	B2.addActionListener(new ActionListener()
    	{
    		public void actionPerformed(ActionEvent e)
    		{ 
    		 for (i=0;i<n;i++)
    		 {
    		  for (j=0;j<n;j++)
    		  {
    		  	if (i==j)
    		  	{
    		  	 ma[i][j]=7;	
    		  	}	
    		  	else
    		  	 if (i<j)
    		  	 {
    		  	  ma[i][j]=4;
    		  	 }
    		  	 else
    		  	 if (i>j)	
    		  	 {
    		  	  ma[i][j]=3; 	 				 		 
    		  	 }	 
    		  }		
    		 }
    		 sw=1;
    		 repaint();		
    		}
    	}	
    	);
    	B3.addActionListener(new ActionListener()
    	{
    		public void actionPerformed(ActionEvent e)
    		{
    		 for (i=0;i<n;i++)
    		 {
    		  for (j=0;j<n;j++)
    		  {
    		  	if (i==j)
    		  	  ma[i][j]=1;
    		  	 else
    		  	  ma[i][j]=0;	 	 
    		  }		
    		 }		
    		 sw=2;	
    		 repaint();
    		}
    	}	
    	);		
		B4.addActionListener(new ActionListener()
    	{
    		public void actionPerformed(ActionEvent e)
    		{
    			setVisible(false); //Cerrar formulario
    		}
    	}	
    	);
	}
 public void paint (Graphics g)
 { int con=0;
   super.paint(g);
   g.setFont(new Font ("ALGERIAN",Font.BOLD,28));
   g.setColor(Color.GREEN);
   if (sw==1)
   {
    g.drawString("MATRIZ TRIANGULAR",10,130);
    g.setColor(Color.CYAN);	
    con=0;	
    for (i=0;i<n;i++)
    { con=con+30;
     for (j=0;j<n;j++)
   	 {
   	  g.drawString(""+ma[i][j],100+(30*j),170+con);	
   	 }	
    }	
   }	
   if (sw==2)
   {
    g.setFont(new Font ("BROADWAY",Font.BOLD,28));
    g.setColor(Color.BLACK);
  
    g.drawString("MATRIZ UNITARIA",10,130);
    g.setColor(Color.RED);	
    con=0;	
    for (i=0;i<n;i++)
    { con=con+30;
     for (j=0;j<n;j++)
   	 {
   	  g.drawString(""+ma[i][j],100+(30*j),170+con);	
   	 }	
    }	
   }	
 }		
}
