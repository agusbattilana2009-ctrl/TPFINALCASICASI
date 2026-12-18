package visual;
import modelo.Persona;
import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import javax.swing.JTextField;


import dao.DAO;
import enums.TipoEstudio;

import javax.swing.JComboBox;
import javax.swing.JFrame;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class panelCrear extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField txtNombre;
	private JTextField txtNacimiento;
	private JTextField txtDni;
	private JComboBox comboBox;
	private JCheckBox cbHijos;
	DAO c = new DAO();


	
	public panelCrear(JFrame marco) {
		setBackground(new Color(197, 175, 216));
		setLayout(null);
		
		
		
		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNombre.setBounds(44, 42, 106, 14);
		add(lblNombre);
		
		JLabel lblNacimiento = new JLabel("Nacimiento:");
		lblNacimiento.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNacimiento.setBounds(44, 86, 106, 14);
		add(lblNacimiento);
		
		JLabel lblEstudios = new JLabel("Estudios:\r\n");
		lblEstudios.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblEstudios.setBounds(44, 168, 106, 14);
		add(lblEstudios);
		
		cbHijos = new JCheckBox("Hijos");
		cbHijos.setFont(new Font("Tahoma", Font.PLAIN, 14));
		cbHijos.setBackground(new Color(197, 175, 216));
		cbHijos.setBounds(138, 201, 97, 23);
		add(cbHijos);
		
		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Persona p1 = capturarDatos();
				DAO c = new DAO();
				c.agregarPersonaPorParametro(p1);
				System.out.println("Se agregó con exito");
			}
			
		});
		
		
		btnGuardar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnGuardar.setBounds(138, 231, 106, 33);
		add(btnGuardar);
		
		txtNombre = new JTextField();
		txtNombre.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtNombre.setBounds(138, 38, 106, 23);
		add(txtNombre);
		txtNombre.setColumns(10);
		
		txtNacimiento = new JTextField();
		txtNacimiento.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtNacimiento.setColumns(10);
		txtNacimiento.setBounds(138, 82, 106, 23);
		add(txtNacimiento);
		
		comboBox = new JComboBox();
		comboBox.setBackground(new Color(255, 255, 255));
		comboBox.setBounds(138, 166, 106, 22);
		add(comboBox);
		comboBox.addItem(TipoEstudio.SECUNDARIO_INCOMPLETO);
		comboBox.addItem(TipoEstudio.SECUNDARIO_COMPLETO);
		comboBox.addItem(TipoEstudio.TERCIARIO_NO_UNIVERSITARIO);
		comboBox.addItem(TipoEstudio.UNIVERSIDAD_INCOMPLETA);
		comboBox.addItem(TipoEstudio.UNIVERSIDAD_COMPLETA);
		
		
		JLabel txtdni = new JLabel("DNI:");
		txtdni.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtdni.setBounds(44, 127, 106, 14);
		add(txtdni);
		
		txtDni = new JTextField();
		txtDni.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtDni.setColumns(10);
		txtDni.setBounds(138, 123, 106, 23);
		add(txtDni);
		
		JButton btnVolver = new JButton("Volver");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marco.setContentPane(new panelMostrar(marco));
				marco.validate();
			}
		});
		btnVolver.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnVolver.setBounds(334, 257, 106, 33);
		add(btnVolver);
		

		
	}
	
	public Persona capturarDatos(){
		String nombre = txtNombre.getText();
		LocalDate nacimiento = LocalDate.parse(txtNacimiento.getText());
		String dni = txtDni.getText();
		boolean tieneHijoas = cbHijos.isSelected();
		TipoEstudio estudios = (TipoEstudio) comboBox.getSelectedItem();
		
		Persona p = new Persona(nombre, nacimiento, dni, tieneHijoas, estudios);
		
		return p;
		
	}
}
