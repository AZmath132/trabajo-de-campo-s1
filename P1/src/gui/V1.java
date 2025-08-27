package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import clases.Estudiante;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;

public class V1 extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JTextField txtcode;
	private JTextField txtname;
	private JTextField txtn1;
	private JTextField txtn2;
	private JButton btnNewButton;
	private JScrollPane scrollPane;
	private JTextArea txtS;
	private JButton btnBorrar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					V1 frame = new V1();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public V1() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblNewLabel = new JLabel("Nombre");
		lblNewLabel.setBounds(10, 36, 46, 14);
		contentPane.add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Código");
		lblNewLabel_1.setBounds(10, 11, 46, 14);
		contentPane.add(lblNewLabel_1);
		
		lblNewLabel_2 = new JLabel("N1");
		lblNewLabel_2.setBounds(10, 62, 46, 14);
		contentPane.add(lblNewLabel_2);
		
		lblNewLabel_3 = new JLabel("N2");
		lblNewLabel_3.setBounds(10, 89, 46, 14);
		contentPane.add(lblNewLabel_3);
		
		txtcode = new JTextField();
		txtcode.setBounds(66, 8, 86, 20);
		contentPane.add(txtcode);
		txtcode.setColumns(10);
		
		txtname = new JTextField();
		txtname.setColumns(10);
		txtname.setBounds(66, 33, 86, 20);
		contentPane.add(txtname);
		
		txtn1 = new JTextField();
		txtn1.setColumns(10);
		txtn1.setBounds(66, 59, 86, 20);
		contentPane.add(txtn1);
		
		txtn2 = new JTextField();
		txtn2.setColumns(10);
		txtn2.setBounds(66, 86, 86, 20);
		contentPane.add(txtn2);
		
		btnNewButton = new JButton("Procesar");
		btnNewButton.addActionListener(this);
		btnNewButton.setBounds(193, 7, 89, 23);
		contentPane.add(btnNewButton);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 123, 414, 112);
		contentPane.add(scrollPane);
		
		txtS = new JTextArea();
		scrollPane.setViewportView(txtS);
		
		btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(193, 58, 89, 23);
		contentPane.add(btnBorrar);

	}
	
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnBorrar) {
			do_btnBorrar_actionPerformed(e);
		}
		if (e.getSource() == btnNewButton) {
			do_btnNewButton_actionPerformed(e);
		}
	}
	protected void do_btnNewButton_actionPerformed(ActionEvent e) {
		int cod=Integer.parseInt(txtcode.getText());
		String nom=txtname.getText();
		double n1=Double.parseDouble(txtn1.getText());
		double n2=Double.parseDouble(txtn2.getText());
		
//CREA UN OBJETO
		Estudiante e1=new Estudiante(cod, nom, n1, n2);
		Listado(e1);
	}
	void Imprimir(String s)
	{
		txtS.append(s+"\n");
	}
	void Imprimir()
	{
		txtS.append("- - - - - - - - - - - - -\n");
	}
	void Listado(Estudiante e)
	{
		Imprimir("El código es: "+e.getCod());
		Imprimir("\nEl nombre es: "+e.getNom());
		Imprimir("\nLa nota 1 es: "+e.getN1());
		Imprimir("\nLa nota 2 es: "+e.getN2());
		Imprimir("El promedio del estudiante es:"+e.Promedio());
	}
	protected void do_btnBorrar_actionPerformed(ActionEvent e) {
	txtcode.setText("");
	txtname.setText("");
	txtn1.setText("");
	txtn2.setText("");
	txtS.setText("");
	txtcode.grabFocus();//ubica el cursor
	}
}
