package visual;

import javax.swing.JFrame;
import javax.swing.JPanel;

import dao.DAO;

import java.awt.Color;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class panelPrincipal extends JPanel {

	private static final long serialVersionUID = 1L;

	DAO c = new DAO();
	
	public panelPrincipal(JFrame marco) {
		setBackground(new Color(255, 206, 231));
		setLayout(null);
		
		JButton btnConsultar = new JButton("Consultar");
		btnConsultar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marco.setContentPane(new panelMostrar(marco));
				marco.validate();
			}
		});
		btnConsultar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnConsultar.setBounds(139, 124, 137, 39);
		add(btnConsultar);
		
		JLabel lblNewLabel = new JLabel("Bienvenido hace tu consulta");
		lblNewLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblNewLabel.setBounds(95, 53, 241, 30);
		add(lblNewLabel);

	}
}
