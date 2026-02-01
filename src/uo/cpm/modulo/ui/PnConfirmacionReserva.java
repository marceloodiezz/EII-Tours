package uo.cpm.modulo.ui;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.text.DefaultCaret;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JButton;

public class PnConfirmacionReserva extends JPanel {

	private static final long serialVersionUID = 1L;
	
	private VentanaPrincipal vP;
	private Locale localizacion;
	private ResourceBundle textos;
	
	private CardLayout cardLayout;
	private JPanel parent;
	
	private JLabel lbTitulo;
	private JScrollPane scpnMensaje;
	private JButton btFinalizar;

	public PnConfirmacionReserva(VentanaPrincipal vP, CardLayout cardLayout, JPanel parent) {
		this.vP = vP;
		this.localizacion = Locale.getDefault(Locale.Category.FORMAT);
		this.textos = ResourceBundle.getBundle("rcs/textos",localizacion);
		
		this.cardLayout = cardLayout;
		this.parent = parent;
		
		this.setBackground(new Color(237, 248, 255));
		this.setBorder(new EmptyBorder(5, 5, 5, 5));
		this.setLayout(null);
		this.setBounds(100, 100, 950, 620);
		
		add(getLbTitulo());
		add(getScpnMensaje());
		add(getBtFinalizar());
		
		addMensaje();
		localizar();

	}
	
	private void localizar() {
		
		getLbTitulo().setText(textos.getString("pnConfirmacionReserva.lbTitulo"));
		
		getBtFinalizar().setText(textos.getString("pnConfirmacionReserva.btFinalizar"));
		String mnemonicFinalizar = textos.getString("pnConfirmacionReserva.btFinalizar.mnemonic");
		getBtFinalizar().setMnemonic(mnemonicFinalizar.charAt(0));
		
	}
	
	private JLabel getLbTitulo() {
		if (lbTitulo == null) {
			lbTitulo = new JLabel();
			lbTitulo.setHorizontalAlignment(SwingConstants.CENTER);
			lbTitulo.setForeground(new Color(60, 94, 151));
			lbTitulo.setFont(new Font("Tahoma", Font.BOLD, 50));
			lbTitulo.setBounds(114, 70, 722, 90);
		}
		return lbTitulo;
	}
	
	private JScrollPane getScpnMensaje() {
		if (scpnMensaje == null) {
			scpnMensaje = new JScrollPane();
			scpnMensaje.setBounds(200, 237, 550, 125);
		}
		return scpnMensaje;
	}
	
	private void addMensaje() {
		JTextArea txtMensjae = new JTextArea();
		
		txtMensjae.setText(textos.getString("pnConfirmacionReserva.txtMensaje"));
		
		txtMensjae.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtMensjae.setForeground(new Color(60, 94, 151));
//		txtMensjae.setBackground(new Color(237, 248, 255));
		
		txtMensjae.setWrapStyleWord(true);
		txtMensjae.setLineWrap(true);
		txtMensjae.setEditable(false);
		
		DefaultCaret caret=new DefaultCaret();
        caret.setUpdatePolicy(DefaultCaret.NEVER_UPDATE); // Evitar el scroll hacia abajo
        txtMensjae.setCaret(caret);
        
        getScpnMensaje().setViewportView(txtMensjae);
	}
	
	private JButton getBtFinalizar() {
		if (btFinalizar == null) {
			btFinalizar = new JButton();
			btFinalizar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					finalizar();
				}
			});
			btFinalizar.setForeground(new Color(60, 94, 151));
			btFinalizar.setFont(new Font("Tahoma", Font.BOLD, 16));
			btFinalizar.setBackground(Color.WHITE);
			btFinalizar.setBounds(330, 420, 290, 60);
		}
		return btFinalizar;
	}
	
	private void finalizar() {
		cardLayout.show(parent, "pnInicio");
		vP.getApp().inicializarAplicacion();
		vP.habilitarMnitAlojamiento(true);
		vP.habilitarMnitParque(true);
	}
}
