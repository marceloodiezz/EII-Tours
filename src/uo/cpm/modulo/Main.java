package uo.cpm.modulo;

import java.awt.EventQueue;

import javax.swing.UIManager;

import uo.cpm.modulo.service.EIITours;
import uo.cpm.modulo.ui.VentanaPrincipal;

public class Main {
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		
		EIITours app = new EIITours();
		
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
					VentanaPrincipal frame = new VentanaPrincipal(app);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

}
