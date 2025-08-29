import java.awt.*;
import java.awt.event.*;
import javax.swing.*; 
public class PROYECTO_SIS extends JFrame {
    JButton B1,B2,B3,B4,B5;
    public PROYECTO_SIS()
    {
    	super("Proyecto");
    	B1=new JButton("INFORMACION");
    	B2=new JButton("VECTORES");
    	B3=new JButton("MATRICES");
    	B4=new JButton("GRAFICOS");
    	B5=new JButton("SALIR");
    	
    	add(B1); B1.setBounds(150,100,120,50);
    	add(B2); B2.setBounds(150,160,120,50);
    	add(B3); B3.setBounds(150,220,120,50);
    	add(B4); B4.setBounds(150,280,120,50);
    	add(B5); B5.setBounds(150,340,120,50);
    	
    	B1.addActionListener(new ActionListener()
    	{
    		public void actionPerformed(ActionEvent e)
    		{
    			DATOS_PERSONALES sis1=new DATOS_PERSONALES();
		    	sis1.setLayout(null);
		    	sis1.setSize(600,600);
		    	sis1.setLocationRelativeTo(null);
		    	sis1.setDefaultCloseOperation(0);
		    	sis1.setVisible(true);
    		}
    	}	
    	);
    	B2.addActionListener(new ActionListener()
    	{
    		public void actionPerformed(ActionEvent e)
    		{
    			MAN_VECTORES sis1=new MAN_VECTORES();
		    	sis1.setLayout(null);
		    	sis1.setSize(600,600);
		    	sis1.setLocationRelativeTo(null);
		    	sis1.setDefaultCloseOperation(0);
		    	sis1.setVisible(true);
    		}
    	}	
    	);
    	B3.addActionListener(new ActionListener()
    	{
    		public void actionPerformed(ActionEvent e)
    		{
    		GEN_MATRIZ sis=new GEN_MATRIZ();
    		 sis.setLayout(null);
    		 sis.setSize(600,600);
    		 sis.setLocationRelativeTo(null);
    		 sis.setDefaultCloseOperation(0);
    		 sis.setVisible(true);		
    		}
    	}	
    	);
    	B4.addActionListener(new ActionListener()
    	{
    		public void actionPerformed(ActionEvent e)
    		{
    		 GRAFICOS sis=new GRAFICOS();
    		 sis.setLayout(null);
    		 sis.setSize(600,600);
    		 sis.setLocationRelativeTo(null);
    		 sis.setDefaultCloseOperation(0);
    		 sis.setVisible(true);	
    		}
    	}	
    	);
        B5.addActionListener(new ActionListener()
    	{
    		public void actionPerformed(ActionEvent e)
    		{
    		 setVisible(false);
    		}
    	}	
    	);
    		
    }
    public static void main(String[] args) {
    	PROYECTO_SIS sis=new PROYECTO_SIS();
    	sis.setLayout(null);
    	sis.setSize(600,600);
    	sis.setLocationRelativeTo(null);
    	sis.setDefaultCloseOperation(0);
    	sis.setVisible(true);
    }
}
