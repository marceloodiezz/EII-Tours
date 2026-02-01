package uo.cpm.modulo.ui;

import java.awt.CardLayout;
import java.awt.Color;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.text.DefaultCaret;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class PnJuego extends JPanel {

	private static final long serialVersionUID = 1L;
	
	private VentanaPrincipal vP;
	private Locale localizacion;
	private ResourceBundle textos;
	
	private CardLayout cardLayout;
	private JPanel parent;
	
	private JLabel lbTitulo;
	private JScrollPane scpnInstrucciones;
	private JPanel pnTablero;
	private DescubreCasilla dC = new DescubreCasilla();

	public PnJuego(VentanaPrincipal vP, CardLayout cardLayout, JPanel parent) {
		addComponentListener(new ComponentAdapter() {
			@Override
			public void componentShown(ComponentEvent e) {
				inicializarPanel();
				localizar();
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
		
		add(getPnTablero());
		add(getLbTitulo());
		add(getScpnInstrucciones());
		
		addInstrucciones();

	}
	
	private void localizar() {
		
		getLbTitulo().setText(textos.getString("pnJuego.lbTitulo"));
		
		for(int i=0; i < vP.getApp().getJuego().getTablero().getDimension(); i++) {
			if(getPnTablero().getComponent(i) instanceof JButton) {
				JButton bt = (JButton) getPnTablero().getComponent(i);
				bt.setText(textos.getString("pnJuego.btCasilla"));
				bt.setToolTipText(textos.getString("pnJuego.btCasilla.tooltip"));
			}
		}
		
	}
	
	private void inicializarPanel() {
		pintarTablero();
	}
	
	private JLabel getLbTitulo() {
		if (lbTitulo == null) {
			lbTitulo = new JLabel();
			lbTitulo.setHorizontalAlignment(SwingConstants.CENTER);
			lbTitulo.setForeground(new Color(60, 94, 151));
			lbTitulo.setFont(new Font("Tahoma", Font.BOLD, 50));
			lbTitulo.setBounds(177, 40, 596, 96);
		}
		return lbTitulo;
	}
	
	private JScrollPane getScpnInstrucciones() {
		if (scpnInstrucciones == null) {
			scpnInstrucciones = new JScrollPane();
			scpnInstrucciones.setBounds(200, 148, 550, 125);
		}
		return scpnInstrucciones;
	}
	
	private void addInstrucciones() {
		JTextArea txtInstrucciones = new JTextArea();
		
		txtInstrucciones.setText(textos.getString("pnJuego.instrucciones"));
		
		txtInstrucciones.setFont(new Font("Tahoma", Font.PLAIN, 17));
		txtInstrucciones.setForeground(new Color(60, 94, 151));
		
		txtInstrucciones.setWrapStyleWord(true);
		txtInstrucciones.setLineWrap(true);
		txtInstrucciones.setEditable(false);
		
		DefaultCaret caret=new DefaultCaret();
        caret.setUpdatePolicy(DefaultCaret.NEVER_UPDATE); // Evitar el scroll hacia abajo
        txtInstrucciones.setCaret(caret);
        
        getScpnInstrucciones().setViewportView(txtInstrucciones);
	}
	
	private JPanel getPnTablero() {
		if (pnTablero == null) {
			pnTablero = new JPanel();
			pnTablero.setBackground(new Color(60, 94, 151));
			pnTablero.setBounds(200, 375, 550, 110);
			pnTablero.setLayout(new GridLayout(1, vP.getApp().getJuego().getTablero().getDimension(), 0, 0));
		}
		return pnTablero;
	}
	
	private void pintarTablero() {
		addCasillas();
		habilitarTablero(true);
	}
	
	private void addCasillas() {
		getPnTablero().removeAll();
		
		for(int i=0; i < vP.getApp().getJuego().getTablero().getDimension(); i++)
			getPnTablero().add(nuevoBoton(i));
		repaint();
		validate();
	}
	
	private JButton nuevoBoton(int i) {
		JButton bt = new JButton();
		bt.setIcon(null);
		bt.setDisabledIcon(null);
		bt.setActionCommand(String.valueOf(i));
		bt.addActionListener(dC);
		bt.setBackground(Color.WHITE);
		bt.setForeground(new Color(60, 94, 151));
		bt.setFont(new Font("Tahoma", Font.BOLD, 40));
		return bt;
	}
	
	class DescubreCasilla implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			int pos = Integer.parseInt(e.getActionCommand());
			descubrir(pos);
		}
	}
	
	private void descubrir(int i) {
		vP.getApp().descubrirCasilla(i);
		
		habilitarTablero(false);
		mostrarCasilla(i);
		comprobarFin();
		registrarReserva();
	}
	
	private void habilitarTablero(boolean estado) {
		for(int i=0; i < getPnTablero().getComponents().length; i++)
			getPnTablero().getComponents()[i].setEnabled(estado);
	}
	
	private void mostrarCasilla(int i) {
		ImageIcon imagen = new ImageIcon(VentanaPrincipal.class.getResource(vP.getApp().obtenerImagenCasilla(i)));
		((JButton) getPnTablero().getComponent(i)).setIcon(imagen);
		((JButton) getPnTablero().getComponent(i)).setDisabledIcon(imagen);
		((JButton) getPnTablero().getComponent(i)).setText("");
	}
	
	private void comprobarFin() {
		if (vP.getApp().isFinJuego()) {
			String mensaje;
			if(vP.getApp().isPremioConseguido())
				mensaje = textos.getString("pnJuego.mensajePremio");
			else
				mensaje = textos.getString("pnJuego.mensajeNada");
			
			JOptionPane.showMessageDialog(null,
											mensaje,
											textos.getString("pnJuego.mensajeTitulo"),
											JOptionPane.INFORMATION_MESSAGE);
		}
		
		cardLayout.show(parent, "pnConfirmacionReserva");
	}
	
	private void registrarReserva() {
		vP.getApp().registrarReserva();
	}
}
