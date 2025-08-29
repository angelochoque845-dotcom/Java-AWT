import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class GRAFICOS extends JFrame{
	JButton B1,B2,B3,B4;
	int sw=0,i,j;
	
	public GRAFICOS(){
		B1=new JButton("LINEAS");
		B2=new JButton("CIRCULOS");
		B3=new JButton("RECTANGULOS");
		B4=new JButton("SALIR");
		add(B1);B1.setBounds(20,50,120,30);
		add(B2);B2.setBounds(150,50,120,30);
		add(B3);B3.setBounds(280,50,120,30);
		add(B4);B4.setBounds(410,50,120,30);
		B1.addActionListener(new ActionListener()
    	{
    		public void actionPerformed(ActionEvent e)
    		{ 
    			sw=1;
    			repaint();
    		}
    	}	
    	);
    	B2.addActionListener(new ActionListener()
    	{
    		public void actionPerformed(ActionEvent e)
    		{ 
    			sw=2;
    			repaint();
    		}
    	}	
    	);
    	B3.addActionListener(new ActionListener()
    	{
    		public void actionPerformed(ActionEvent e)
    		{ 
    			sw=3;
    			repaint();
    		}
    	}	
    	);
    	B4.addActionListener(new ActionListener()
    	{
    		public void actionPerformed(ActionEvent e)
    		{ 
    			setVisible(false);
    		}
    	}	
    	);
	}
	public void paint(Graphics g){
		super.paint(g);
		g.setFont(new Font ("ALGERIAN",Font.BOLD,28));
		if(sw==1){
			g.setColor(Color.BLUE);
			g.drawString("LINEAS",250,150);
			g.drawLine(0,0,600,600);
			g.setColor(Color.RED);
			for(i=1;i<200;i+=10){
				g.drawLine(300,150,i,550);
			}
			g.setColor(Color.BLUE);
			for(i=200;i<400;i+=10){
				g.drawLine(300,150,i,550);
			}
			g.setColor(Color.GREEN);
			for(i=400;i<580;i+=10){
				g.drawLine(300,150,i,550);
			}	


			g.setColor(Color.DARK_GRAY);
			int x[]={120,60,180};
			int y[]={80,180,180};
			int puntos=3;
			g.setColor(Color.DARK_GRAY);
			g.fillPolygon(x, y, puntos);

			int x2[]={50,50,80,110,110,80};
			int y2[]={90,50,30,50,90,80};
			int puntos2=6;
			g.setColor(Color.BLUE);
			g.fillPolygon(x2, y2, puntos2);
			
			
		}
		if(sw==2){
			g.setColor(Color.BLUE);
			g.drawString("CIRCULOS",200,150);
			g.drawOval(100,100,50,50);
			
			g.setColor(Color.RED);
			g.drawOval(300,300,150,100);
			
			g.setColor(Color.CYAN);
			g.drawOval(400,100,80,200);
			for(i=1;i<500;i+=10){
				g.setColor(Color.BLACK);
				g.drawOval(i,i+100,70,70);
			}
			g.setColor(Color.DARK_GRAY);
			for(i=1;i<500;i+=50){
				g.drawOval(i,150,70,70);				
			}
			g.setColor(Color.RED);
			for(i=1;i<550;i+=50){
				j++;
				if(j%2==0){
					g.setColor(Color.BLUE);
					g.fillOval(i,530,50,50);
				}
				else{
					g.setColor(Color.ORANGE);
					g.fillOval(i,530,50,50);
				}
			}
		}
		if(sw==3){
			g.setColor(Color.BLUE);
			g.drawString("RECTANGULO",200,150);
			g.drawRect(100,100,50,50);
			
			g.setColor(Color.RED);
			g.drawRect(300,300,150,100);
			
			g.setColor(Color.CYAN);
			g.drawRect(400,100,80,200);
			for(i=1;i<500;i+=10){
				g.setColor(Color.BLACK);
				g.drawRect(i,i+100,70,70);
			}
			g.setColor(Color.DARK_GRAY);
			for(i=1;i<500;i+=50){
				g.setColor(Color.RED);
				g.drawRect(i,150,70,70);				
			}
			g.setColor(Color.RED);
			for(i=1;i<550;i+=50){
				j++;
				if(j%2==0){
						g.setColor(Color.MAGENTA);
					g.fillRect(i,530,50,50);
				}
				else{
					g.setColor(Color.YELLOW);
					g.fillRect(i,530,50,50);
				}
				
			}
		}
	}
}
