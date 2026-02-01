package uo.cpm.modulo.ui;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.text.DefaultCaret;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class PnAlojamiento extends JPanel {

	private static final long serialVersionUID = 1L;
	
	private VentanaPrincipal vP;
	private Locale localizacion;
	private ResourceBundle textos;
	
	private CardLayout cardLayout;
	private JPanel parent;
	
	private JLabel lbAlojamiento;
	private JScrollPane scpnInformacion;
	private JButton btVolver;
	private JButton btContinuar;

	public PnAlojamiento(VentanaPrincipal vP, CardLayout cardLayout, JPanel parent) {
		addComponentListener(new ComponentAdapter() {
			@Override
			public void componentShown(ComponentEvent e) {
				asociaImagenAlojamiento();
				addInformacionAlojamiento();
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
		
		add(getLbAlojamiento());
		add(getScpnInformacion());
		add(getBtVolver());
		add(getBtContinuar());
		
		localizar();

	}
	
	private void localizar() {
		
		getBtVolver().setText(textos.getString("pnAlojamiento.btVolver"));
		String mnemonicVolver = textos.getString("pnAlojamiento.btVolver.mnemonic");
		getBtVolver().setMnemonic(mnemonicVolver.charAt(0));
		
		getBtContinuar().setText(textos.getString("pnAlojamiento.btContinuar"));
		String mnemonicContinuar = textos.getString("pnAlojamiento.btContinuar.mnemonic");
		getBtContinuar().setMnemonic(mnemonicContinuar.charAt(0));
		
	}
	
	private JLabel getLbAlojamiento() {
		if (lbAlojamiento == null) {
			lbAlojamiento = new JLabel();
			lbAlojamiento.setBounds(216, 20, 518, 288);
		}
		return lbAlojamiento;
	}
	
	private void asociaImagenAlojamiento() {
		JLabel label = getLbAlojamiento();
		String rutaImagen = vP.getApp().getAlojamientoEscogido().getImagen();
		
		setImagenAdaptada(label, rutaImagen);
	}
	
	private void setImagenAdaptada(JLabel label, String rutaImagen) {
		Image imgOriginal = new ImageIcon(getClass().getResource(rutaImagen)).getImage();
		Image imgEscalada = imgOriginal.getScaledInstance(label.getWidth(), label.getHeight(), Image.SCALE_SMOOTH);
		label.setIcon(new ImageIcon(imgEscalada));
	}
	
	private void addInformacionAlojamiento() {
		JTextArea txtaInformacion = new JTextArea();
		
		String informacion = vP.getApp().getAlojamientoEscogido().getInformacionDetallada();
		txtaInformacion.setText(informacion);
		
		txtaInformacion.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtaInformacion.setForeground(new Color(60, 94, 151));
		
		txtaInformacion.setWrapStyleWord(true);
		txtaInformacion.setLineWrap(true);
		txtaInformacion.setEditable(false);
		
		DefaultCaret caret=new DefaultCaret();
        caret.setUpdatePolicy(DefaultCaret.NEVER_UPDATE); // Evitar el scroll hacia abajo
        txtaInformacion.setCaret(caret);
        
		getScpnInformacion().setViewportView(txtaInformacion);
	}
	
	private JScrollPane getScpnInformacion() {
		if (scpnInformacion == null) {
			scpnInformacion = new JScrollPane();
			scpnInformacion.setBounds(35, 320, 880, 170);
		}
		return scpnInformacion;
	}
	
	private JButton getBtVolver() {
		if (btVolver == null) {
			btVolver = new JButton();
			btVolver.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					vP.getApp().setCodigoParqueParquesFiltrado(null);
					cardLayout.show(parent, "pnCatalogoAlojamientos");
				}
			});
			btVolver.setForeground(new Color(60, 94, 151));
			btVolver.setFont(new Font("Tahoma", Font.BOLD, 14));
			btVolver.setBackground(Color.WHITE);
			btVolver.setBounds(35, 500, 115, 37);
		}
		return btVolver;
	}
	
	private JButton getBtContinuar() {
		if (btContinuar == null) {
			btContinuar = new JButton();
			btContinuar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					cardLayout.show(parent, "pnDatosAlojamiento");
				}
			});
			btContinuar.setForeground(new Color(60, 94, 151));
			btContinuar.setFont(new Font("Tahoma", Font.BOLD, 14));
			btContinuar.setBackground(Color.WHITE);
			btContinuar.setBounds(800, 500, 115, 37);
		}
		return btContinuar;
	}

}
