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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.text.NumberFormat;

public class PnRegistro extends JPanel {

	private static final long serialVersionUID = 1L;

	private VentanaPrincipal vP;
	private Locale localizacion;
	private ResourceBundle textos;
	
	private CardLayout cardLayout;
	private JPanel parent;
	
	private JLabel lbTitulo;
	private JLabel lbNombreYApellidos;
	private JTextField txtNombreYApellidos;
	private JLabel lbIDCliente;
	private JTextField txtIDCliente;
	private JLabel lbComentarios;
	private JScrollPane scpnComentarios;
	private JTextArea txtComentarios;
	private JLabel lbCamposObligatorios;
	private JLabel lbPrecio;
	private JTextField txtPrecio;
	private JButton btVolver;
	private JButton btContinuar;
	
	public PnRegistro(VentanaPrincipal vP, CardLayout cardLayout, JPanel parent) {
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
		
		add(getLbTitulo());
		add(getLbNombreYApellidos());
		add(getTxtNombreYApellidos());
		add(getLbIDCliente());
		add(getTxtIDCliente());
		add(getLbComentarios());
		add(getScpnComentarios());
		add(getLbCamposObligatorios());
		add(getLbPrecio());
		add(getTxtPrecio());
		add(getBtVolver());
		add(getBtContinuar());

	}
	
	private void localizar() {
		
		getLbTitulo().setText(textos.getString("pnRegistro.lbTitulo"));
		
		getLbNombreYApellidos().setText(textos.getString("pnRegistro.lbNombreYApellidos"));
		String mnemonicNombre = textos.getString("pnRegistro.lbNombreYApellidos.mnemonic");
		getLbNombreYApellidos().setDisplayedMnemonic(mnemonicNombre.charAt(0));
		
		getLbIDCliente().setText(textos.getString("pnRegistro.lbIDCliente"));
		String mnemonicID = textos.getString("pnRegistro.lbIDCliente.mnemonic");
		getLbIDCliente().setDisplayedMnemonic(mnemonicID.charAt(0));
		
		getLbComentarios().setText(textos.getString("pnRegistro.lbComentarios"));
		String mnemonicComentarios = textos.getString("pnRegistro.lbComentarios.mnemonic");
		getLbComentarios().setDisplayedMnemonic(mnemonicComentarios.charAt(0));
		
		getLbCamposObligatorios().setText(textos.getString("pnRegistro.lbCamposObligatorios"));
		
		getLbPrecio().setText(textos.getString("pnRegistro.lbPrecio"));
		
		getBtVolver().setText(textos.getString("pnRegistro.btVolver"));
		String mnemonicVolver = textos.getString("pnRegistro.btVolver.mnemonic");
		getBtVolver().setMnemonic(mnemonicVolver.charAt(0));
		
		getBtContinuar().setText(textos.getString("pnRegistro.btContinuar"));
		String mnemonicContinuar = textos.getString("pnRegistro.btContinuar.mnemonic");
		getBtContinuar().setMnemonic(mnemonicContinuar.charAt(0));
		
	}
	
	private void inicializarPanel() {
		getTxtNombreYApellidos().setText("");
		getTxtIDCliente().setText("");
		getTxtComentarios().setText("");
		actualizarPrecio();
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
	
	private JLabel getLbNombreYApellidos() {
		if (lbNombreYApellidos == null) {
			lbNombreYApellidos = new JLabel();
			lbNombreYApellidos.setLabelFor(getTxtNombreYApellidos());
			lbNombreYApellidos.setForeground(new Color(60, 94, 151));
			lbNombreYApellidos.setFont(new Font("Tahoma", Font.BOLD, 16));
			lbNombreYApellidos.setBounds(217, 115, 210, 35);
		}
		return lbNombreYApellidos;
	}
	
	private JTextField getTxtNombreYApellidos() {
		if (txtNombreYApellidos == null) {
			txtNombreYApellidos = new JTextField();
			txtNombreYApellidos.setBackground(Color.WHITE);
			txtNombreYApellidos.setForeground(new Color(60, 94, 151));
			txtNombreYApellidos.setFont(new Font("Tahoma", Font.PLAIN, 16));
			txtNombreYApellidos.setBounds(424, 115, 310, 35);
			txtNombreYApellidos.setColumns(10);
		}
		return txtNombreYApellidos;
	}
	
	private JLabel getLbIDCliente() {
		if (lbIDCliente == null) {
			lbIDCliente = new JLabel();
			lbIDCliente.setLabelFor(getTxtIDCliente());
			lbIDCliente.setForeground(new Color(60, 94, 151));
			lbIDCliente.setFont(new Font("Tahoma", Font.BOLD, 16));
			lbIDCliente.setBounds(217, 195, 210, 35);
		}
		return lbIDCliente;
	}
	
	private JTextField getTxtIDCliente() {
		if (txtIDCliente == null) {
			txtIDCliente = new JTextField();
			txtIDCliente.setBackground(Color.WHITE);
			txtIDCliente.setForeground(new Color(60, 94, 151));
			txtIDCliente.setFont(new Font("Tahoma", Font.PLAIN, 16));
			txtIDCliente.setBounds(424, 195, 310, 35);
			txtIDCliente.setColumns(10);
		}
		return txtIDCliente;
	}
	
	private JLabel getLbComentarios() {
		if (lbComentarios == null) {
			lbComentarios = new JLabel();
			lbComentarios.setLabelFor(getTxtComentarios());
			lbComentarios.setForeground(new Color(60, 94, 151));
			lbComentarios.setFont(new Font("Tahoma", Font.BOLD, 16));
			lbComentarios.setBounds(217, 275, 210, 35);
		}
		return lbComentarios;
	}
	
	private JScrollPane getScpnComentarios() {
		if (scpnComentarios == null) {
			scpnComentarios = new JScrollPane();
			scpnComentarios.setBounds(424, 275, 310, 125);
			scpnComentarios.setViewportView(getTxtComentarios());
		}
		return scpnComentarios;
	}
	
	private JTextArea getTxtComentarios() {
		if (txtComentarios == null) {
			txtComentarios = new JTextArea();
			txtComentarios.setBackground(Color.WHITE);
			txtComentarios.setForeground(new Color(60, 94, 151));
			txtComentarios.setFont(new Font("Tahoma", Font.PLAIN, 16));
			
			txtComentarios.setWrapStyleWord(true);
			txtComentarios.setLineWrap(true);
		}
		return txtComentarios;
	}
	
	private JLabel getLbCamposObligatorios() {
		if (lbCamposObligatorios == null) {
			lbCamposObligatorios = new JLabel();
			lbCamposObligatorios.setForeground(new Color(60, 94, 151));
			lbCamposObligatorios.setFont(new Font("Tahoma", Font.PLAIN, 14));
			lbCamposObligatorios.setBounds(217, 410, 210, 35);
		}
		return lbCamposObligatorios;
	}
	
	private JLabel getLbPrecio() {
		if (lbPrecio == null) {
			lbPrecio = new JLabel();
			lbPrecio.setForeground(new Color(60, 94, 151));
			lbPrecio.setFont(new Font("Tahoma", Font.BOLD, 16));
			lbPrecio.setBounds(590, 500, 115, 35);
		}
		return lbPrecio;
	}
	
	private JTextField getTxtPrecio() {
		if (txtPrecio == null) {
			txtPrecio = new JTextField();
			txtPrecio.setEditable(false);
			txtPrecio.setBackground(Color.WHITE);
			txtPrecio.setForeground(new Color(60, 94, 151));
			txtPrecio.setFont(new Font("Tahoma", Font.PLAIN, 16));
			txtPrecio.setBounds(660, 500, 100, 35);
			txtPrecio.setColumns(10);
		}
		return txtPrecio;
	}
	
	private void actualizarPrecio() {
		double total = vP.getApp().getPrecioFinal();
	    getTxtPrecio().setText(formatoMoneda(total));
	}
	
	private String formatoMoneda(double valor) {
		NumberFormat nf = NumberFormat.getCurrencyInstance(localizacion);
		return nf.format(valor);
	}
	
	private JButton getBtVolver() {
		if (btVolver == null) {
			btVolver = new JButton();
			btVolver.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					cardLayout.show(parent, "pnReservaExtra");
				}
			});
			btVolver.setBackground(Color.WHITE);
			btVolver.setForeground(new Color(60, 94, 151));
			btVolver.setFont(new Font("Tahoma", Font.BOLD, 14));
			btVolver.setBounds(35, 500, 115, 37);
		}
		return btVolver;
	}
	
	private JButton getBtContinuar() {
		if (btContinuar == null) {
			btContinuar = new JButton();
			btContinuar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					comprobarCamposObligatorios();
				}
			});
			btContinuar.setForeground(new Color(60, 94, 151));
			btContinuar.setFont(new Font("Tahoma", Font.BOLD, 14));
			btContinuar.setBackground(Color.WHITE);
			btContinuar.setBounds(800, 500, 115, 37);
		}
		return btContinuar;
	}
	
	private void comprobarCamposObligatorios() {
		if(camposObligatoriosVacios())
			JOptionPane.showMessageDialog(this,
											textos.getString("pnRegistro.errorCamposObligatorios"),
											textos.getString("pnRegistro.errorCamposObligatoriosTitulo"),
											JOptionPane.ERROR_MESSAGE);
		
		else {
			registrarDatosCliente();
			cardLayout.show(parent, "pnResumenReserva");
		}
	}
	
	private boolean camposObligatoriosVacios() {
		if(getTxtNombreYApellidos().getText().isBlank() || getTxtNombreYApellidos().getText().isEmpty() || 
			getTxtIDCliente().getText().isBlank() || getTxtIDCliente().getText().isEmpty())
			return true;
		return false;
	}
	
	private void registrarDatosCliente() {
		String nombreYApellidos = getTxtNombreYApellidos().getText();
		String idCliente = getTxtIDCliente().getText();
		String comentarios = getTxtComentarios().getText();
		
		vP.getApp().registrarDatosCliente(nombreYApellidos, idCliente, comentarios);
	}

}
