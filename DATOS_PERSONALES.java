import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
class DATOS_PERSONALES extends JFrame {
	JTextField no,di;
	JComboBox lu,se;
	JLabel l1,l2,l3,l4;
	JButton b1,b2;
	JTextArea REP;
	public DATOS_PERSONALES()
	{
		super("DATOS PERSONALES");
		l1=new JLabel("INGRESE NOMBRE:");
		l2=new JLabel("INGRESE DIRECCION:");
		l3=new JLabel("SELECCIONE CIUDAD:");
		l4=new JLabel("SELECCIONE SEXO:");
		no=new JTextField();
		di=new JTextField();
		lu=new JComboBox();
		lu.addItem("ORURO");
		lu.addItem("LA PAZ");
		lu.addItem("COCHABAMBA");
		lu.addItem("SANTA CRUZ");
		lu.addItem("POTOSI");
		lu.addItem("BENI");
		lu.addItem("PANDO");
		lu.addItem("SUCRE");
		lu.addItem("TARIJA");
		lu.addItem("EL ALTO");
		se=new JComboBox();
		se.addItem("MASCULINO");
		se.addItem("FEMENINO");
		b1=new JButton("GRABAR");
		b2=new JButton("SALIR");
		REP = new JTextArea();
		add(l1);l1.setBounds(20,50,130,50);
		add(no);no.setBounds(160,100,150,30);
		add(l2);l2.setBounds(20,160,130,50);
		add(di);di.setBounds(160,160,150,30);
		add(l3);l3.setBounds(20,220,130,50);
		add(lu);lu.setBounds(160,220,100,50);
		add(l4);l4.setBounds(20,280,130,50);
		add(se);se.setBounds(160,280,100,50);
		
		
		add(b1);
		b1.setBounds(50,340,160,30);
		add(b2);
		b2.setBounds(250,340,160,30);
		add(REP);
		REP.setBounds(10,400,500,100);
		b1.addActionListener(new ActionListener()
    	{
    		public void actionPerformed(ActionEvent e)
    		{
    		}
    	}	
    	);
    	b2.addActionListener(new ActionListener()
    	{
    		public void actionPerformed(ActionEvent e)
    		{
    			setVisible(false);
    		}
    	}	
    	);
	}
}