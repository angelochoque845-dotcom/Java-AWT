import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
class MAN_VECTORES extends JFrame {
	JLabel l1;
	JTextField t1;
	JButton B1,B2,B3,B4;
	int n=0,cp=0,ci=0;
	int ed[],vp[],vi[];
	public MAN_VECTORES()
	{ super("VECTORES");
	    ed=new int[100];
	    vp=new int[100];
	    vi=new int[100];
	    l1=new JLabel("ING.NUMERO");
	    t1=new JTextField(); 
		B1=new JButton("ACEPTAR");
		B2=new JButton("PASAR");
		B3=new JButton("VER");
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
    		{ int nu;
    		  nu=Integer.parseInt(t1.getText());
    		  ed[n]=nu;
    		  t1.setText("");
    		  t1.setFocusable(true);
    		  n++;
    		}
    	}	
    	);
    	B2.addActionListener(new ActionListener()
    	{
    		public void actionPerformed(ActionEvent e)
    		{ int i;
    		  cp=0;
    		  ci=0;
    		  String cad="",cad1="",cad2="";
    		  for (i=0;i<n;i++)
    		  {
    		  	cad=cad+" "+ed[i]+"\n";
    		  	if (ed[i]%2==0)
    		  	{
    		  	 vp[cp]=ed[i];
    		  	 cad1=cad1+" "+vp[cp]+"\n";
    		  	 cp++; 	
    		  	}
    		  	else
    		  	{
    		  	 vi[ci]=ed[i];
    		  	 cad2=cad2+" "+vi[ci]+"\n";
    		  	 ci++; 	 	
    		  	}		
    		  }	    		  
    		 JOptionPane.showMessageDialog(null,"VECTOR ORIGINAL\n"+cad+"\nVECTOR PARES\n"+cad1+"\nVECTOR IMPAR\n"+cad2);	 	
    		}
    	}	
    	);
    	B3.addActionListener(new ActionListener()
    	{
    		public void actionPerformed(ActionEvent e)
    		{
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
 { int i;
   super.paint(g);
   g.setFont(new Font ("ALGERIAN",Font.BOLD,28));
   g.setColor(Color.GREEN);
   g.drawString("ORIGINAL",10,130);
   g.setColor(Color.CYAN);	
   for (i=0;i<n;i++)
   {
   	g.drawString(""+ed[i],100,170+(30*i));
   }
   g.setColor(Color.YELLOW);
   g.drawString("PARES",170,130);
   g.setColor(Color.RED);	
   for (i=0;i<cp;i++)
   {
   	g.drawString(""+vp[i],180,170+(30*i));
   }
   g.setColor(Color.BLUE);
   g.drawString("IMPARES",350,130);
   g.setColor(Color.RED);	
   for (i=0;i<ci;i++)
   {
   	g.drawString(""+vi[i],350,170+(30*i));
   }		
 }		
}