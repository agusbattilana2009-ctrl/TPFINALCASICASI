package principal;

import javax.swing.JFrame;

import dao.DAO;
import visual.panelPrincipal;

public class APP {
	public static void main(String[] args) {
		JFrame marco = new JFrame();
		marco.setVisible(true);
		marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		marco.setBounds(400,400,600,600);
		marco.setContentPane(new panelPrincipal(marco));
		marco.validate();
	}
	
}
