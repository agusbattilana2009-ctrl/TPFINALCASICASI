package visual;

import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JFrame;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import dao.DAO;
import modelo.Persona;

import javax.swing.JList;
import javax.swing.JScrollPane;
import java.awt.Font;

public class panelMostrar extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTable table;
	private JButton btnEliminar;
	DAO c = new DAO();
	DefaultTableModel modelo;
	Object[] columnas = new Object[] { "Nombre", "Nacimiento", "dni", "tieneHijoas", "estudios" };
	
	

	public panelMostrar(JFrame marco) {
		setBackground(new Color(101, 80, 114));
		setLayout(null);
		
	
		
		JButton btnNuevo = new JButton("Nueva persona");
		btnNuevo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marco.setContentPane(new panelCrear(marco));
				marco.validate();
			}
		});
		btnNuevo.setBounds(289, 89, 89, 23);
		add(btnNuevo);
		
		btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        int filaSeleccionada = table.getSelectedRow();

		        if (filaSeleccionada != -1) {
		            String dni = modelo.getValueAt(filaSeleccionada, 2).toString();

		            c.eliminarPorParametro(dni);

		            llenarTabla();
		        }
		    }
		});
		btnEliminar.setBounds(289, 142, 89, 23);
		add(btnEliminar);
		
		JButton btnModificar = new JButton("Modificar");
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marco.setContentPane(new panelActualizar(marco));
				marco.validate();
			}
		});
		btnModificar.setBounds(289, 204, 89, 23);
		add(btnModificar);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(34, 89, 229, 147);
		add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		
		llenarTabla();
		
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane.setRowHeaderView(scrollPane_1);
		
		JButton btnVolver = new JButton("Volver");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marco.setContentPane(new panelPrincipal(marco));
				marco.validate();
			}
		});
		btnVolver.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnVolver.setBounds(328, 262, 106, 33);
		add(btnVolver);

	}
	
public void llenarTabla() {
		
		modelo = new DefaultTableModel(columnas, 0);
		table.setModel(modelo); 
		for (Persona p : c.consultar()) { 
		modelo.addRow(new Object[] {p.getNombre(),p.getNacimiento(),p.getDni(),p.getTieneHijoas(),p.getTipoEstudio()});
		} 

	}
	public void vaciarTabla() {
	modelo.setRowCount(0); 
	}
}
