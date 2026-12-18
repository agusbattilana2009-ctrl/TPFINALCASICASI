package visual;

import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;

import dao.DAO;
import enums.TipoEstudio;
import modelo.Persona;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JCheckBox;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.awt.event.ActionEvent;

public class panelActualizar extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textNombre;
	private JTextField textNacimiento;
	private JTextField textDni;
	private JComboBox comboBox;
	private JCheckBox cbHijos;
	DAO c = new DAO();
	JComboBox comboBox_1;

	
	public panelActualizar(JFrame marco) {
		
		setBackground(new Color(197, 175, 216));
		setLayout(null);
		
		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(39, 43, 106, 14);
		lblNombre.setFont(new Font("Tahoma", Font.PLAIN, 16));
		add(lblNombre);
		
		textNombre = new JTextField();
		textNombre.setBounds(137, 39, 106, 23);
		textNombre.setFont(new Font("Tahoma", Font.PLAIN, 15));
		textNombre.setColumns(10);
		add(textNombre);
		
		JButton btnVolver = new JButton("Volver");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marco.setContentPane(new panelMostrar(marco));
				marco.validate();
			}
		});
		btnVolver.setBounds(334, 256, 106, 33);
		btnVolver.setFont(new Font("Tahoma", Font.PLAIN, 16));
		add(btnVolver);
		

JButton btnGuardar = new JButton("Guardar");

btnGuardar.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {

        String dni = (String) comboBox_1.getSelectedItem();

        if (dni != null) {

            String nombre = textNombre.getText();
            LocalDate nacimiento = LocalDate.parse(textNacimiento.getText());
            TipoEstudio estudios = (TipoEstudio) comboBox.getSelectedItem();
            boolean hijos = cbHijos.isSelected();

            Persona p = new Persona(nombre, nacimiento, dni, hijos, estudios);

            c.actualizar(p);

        }
    }
});

btnGuardar.setBounds(137, 236, 106, 33);
btnGuardar.setFont(new Font("Tahoma", Font.PLAIN, 16));
add(btnGuardar);

		
		textNacimiento = new JTextField();
		textNacimiento.setBounds(137, 83, 106, 23);
		textNacimiento.setFont(new Font("Tahoma", Font.PLAIN, 15));
		textNacimiento.setColumns(10);
		add(textNacimiento);
		
		textDni = new JTextField();
		textDni.setBounds(137, 123, 106, 23);
		textDni.setFont(new Font("Tahoma", Font.PLAIN, 15));
		textDni.setColumns(10);
		add(textDni);
		
		JLabel lblNacimiento = new JLabel("Nacimiento:");
		lblNacimiento.setBounds(39, 87, 106, 14);
		lblNacimiento.setFont(new Font("Tahoma", Font.PLAIN, 16));
		add(lblNacimiento);
		
		JLabel txtdni = new JLabel("DNI:");
		txtdni.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtdni.setBounds(39, 129, 106, 14);
		add(txtdni);
		
		comboBox = new JComboBox();
		comboBox.setBackground(new Color(255, 255, 255));
		comboBox.setBounds(138, 166, 106, 22);
		add(comboBox);
		comboBox.addItem(TipoEstudio.SECUNDARIO_INCOMPLETO);
		comboBox.addItem(TipoEstudio.SECUNDARIO_COMPLETO);
		comboBox.addItem(TipoEstudio.TERCIARIO_NO_UNIVERSITARIO);
		comboBox.addItem(TipoEstudio.UNIVERSIDAD_INCOMPLETA);
		comboBox.addItem(TipoEstudio.UNIVERSIDAD_COMPLETA);
		
		cbHijos = new JCheckBox("Hijos");
		cbHijos.setFont(new Font("Tahoma", Font.PLAIN, 14));
		cbHijos.setBackground(new Color(197, 175, 216));
		cbHijos.setBounds(137, 206, 97, 23);
		add(cbHijos);
		
		JLabel lblEstudios = new JLabel("Estudios:\r\n");
		lblEstudios.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblEstudios.setBounds(39, 172, 106, 14);
		add(lblEstudios);
		
		JLabel lblNewLabel = new JLabel("Escribe el dni para modificar");
		lblNewLabel.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		lblNewLabel.setBounds(220, -4, 230, 32);
		add(lblNewLabel);
		
		comboBox_1 = new JComboBox<String>();
		comboBox_1.setBackground(Color.WHITE);
		comboBox_1.setBounds(285, 35, 106, 22);
		add(comboBox_1);

		llenarComboDni();

	}
	
	public void llenarComboDni() {
	    comboBox_1.removeAllItems();

	    for (String dni : c.consultarDni()) {
	        comboBox_1.addItem(dni);
	    }
	}
}
