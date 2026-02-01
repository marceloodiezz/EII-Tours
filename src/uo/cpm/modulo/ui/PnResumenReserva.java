package uo.cpm.modulo.ui;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.text.DefaultCaret;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class PnResumenReserva extends JPanel {

	private static final long serialVersionUID = 1L;

	private VentanaPrincipal vP;
	private Locale localizacion;
	private ResourceBundle textos;
	
	private CardLayout cardLayout;
	private JPanel parent;
	
	private JLabel lbTitulo;
	private JScrollPane scpnResumen;
	private JButton btVolver;
	private JButton btFinalizar;
	
	public PnResumenReserva(VentanaPrincipal vP, CardLayout cardLayout, JPanel parent) {
		addComponentListener(new ComponentAdapter() {
			@Override
			public void componentShown(ComponentEvent e) {
				localizar();
				addResumenReserva();
			}
		});
		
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
		add(getScpnResumen());
		add(getBtVolver());
		add(getBtFinalizar());

	}
	
	private void localizar() {
		
		getLbTitulo().setText(textos.getString("pnResumen.lbTitulo"));
		
		getBtVolver().setText(textos.getString("pnResumen.btVolver"));
		String mnemonicVolver = textos.getString("pnResumen.btVolver.mnemonic");
		getBtVolver().setMnemonic(mnemonicVolver.charAt(0));
		
		getBtFinalizar().setText(textos.getString("pnResumen.btFinalizar"));
		String mnemonicFinalizar = textos.getString("pnResumen.btFinalizar.mnemonic");
		getBtFinalizar().setMnemonic(mnemonicFinalizar.charAt(0));
		
	}
	
	private JLabel getLbTitulo() {
		if (lbTitulo == null) {
			lbTitulo = new JLabel();
			lbTitulo.setHorizontalAlignment(SwingConstants.CENTER);
			lbTitulo.setForeground(new Color(60, 94, 151));
			lbTitulo.setFont(new Font("Tahoma", Font.BOLD, 30));
			lbTitulo.setBounds(220, 40, 510, 35);
		}
		return lbTitulo;
	}
	
	private JScrollPane getScpnResumen() {
		if (scpnResumen == null) {
			scpnResumen = new JScrollPane();
			scpnResumen.setBounds(175, 105, 600, 338);
		}
		return scpnResumen;
	}
	
	private void addResumenReserva() {
		JTextArea txtResumen = new JTextArea();
		
		String informacion = vP.getApp().getReserva().toString();
		txtResumen.setText(informacion);
		
		txtResumen.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtResumen.setForeground(new Color(60, 94, 151));
		
		txtResumen.setWrapStyleWord(true);
		txtResumen.setLineWrap(true);
		txtResumen.setEditable(false);
		
		DefaultCaret caret=new DefaultCaret();
        caret.setUpdatePolicy(DefaultCaret.NEVER_UPDATE); // Evitar el scroll hacia abajo
        txtResumen.setCaret(caret);
        
        getScpnResumen().setViewportView(txtResumen);
	}
	
	private JButton getBtVolver() {
		if (btVolver == null) {
			btVolver = new JButton();
			btVolver.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					cardLayout.show(parent, "pnRegistro");
				}
			});
			btVolver.setBackground(Color.WHITE);
			btVolver.setForeground(new Color(60, 94, 151));
			btVolver.setFont(new Font("Tahoma", Font.BOLD, 14));
			btVolver.setBounds(35, 500, 170, 37);
		}
		return btVolver;
	}
	
	private JButton getBtFinalizar() {
		if (btFinalizar == null) {
			btFinalizar = new JButton();
			btFinalizar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					cardLayout.show(parent, "pnJuego");
				}
			});
			btFinalizar.setForeground(new Color(60, 94, 151));
			btFinalizar.setFont(new Font("Tahoma", Font.BOLD, 14));
			btFinalizar.setBackground(Color.WHITE);
			btFinalizar.setBounds(745, 500, 170, 37);
		}
		return btFinalizar;
	}

}
