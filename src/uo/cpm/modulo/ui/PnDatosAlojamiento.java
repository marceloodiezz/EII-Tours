package uo.cpm.modulo.ui;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.MessageFormat;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class PnDatosAlojamiento extends JPanel {

	private static final long serialVersionUID = 1L;
	
	private VentanaPrincipal vP;
	private Locale localizacion;
	private ResourceBundle textos;
	
	private CardLayout cardLayout;
	private JPanel parent;
	
	private JLabel lbAlojamiento;
	private JLabel lbFechaEntrada;
	private JComboBox<String> cmbxFechaEntrada;
	private JLabel lbFechaSalida;
	private JComboBox<String> cmbxFechaSalida;
	private JLabel lbNumNoches;
	private JTextField txtNumNoches;
	private JLabel lbNumPersonas;
	private JSpinner spNumPersonas;
	private JLabel lbNumHabitaciones;
	private JSpinner spNumHabitaciones;
	private JLabel lbPrecio;
	private JTextField txtPrecio;
	private JButton btVolver;
	private JButton btContinuar;
	private JLabel lbOferta;

	public PnDatosAlojamiento(VentanaPrincipal vP, CardLayout cardLayout, JPanel parent) {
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
		
		add(getLbAlojamiento());
		add(getLbFechaEntrada());
		add(getCmbxFechaEntrada());
		add(getLbFechaSalida());
		add(getCmbxFechaSalida());
		add(getLbNumNoches());
		add(getTxtNumNoches());
		add(getLbNumPersonas());
		add(getSpNumPersonas());
		add(getLbNumHabitaciones());
		add(getSpNumHabitaciones());
		add(getLbPrecio());
		add(getTxtPrecio());
		add(getBtVolver());
		add(getBtContinuar());
		add(getLbOferta());

	}
	
	private void localizar() {
		
		String alojamiento = MessageFormat.format(
									textos.getString("pnDatosAlojamiento.lbAlojamiento"),
									vP.getApp().getAlojamientoEscogido().getDenominacion());
		getLbAlojamiento().setText(alojamiento);
		
		getLbFechaEntrada().setText(textos.getString("pnDatosAlojamiento.lbFechaEntrada"));
		String mnemonicFechaEntrada = textos.getString("pnDatosAlojamiento.lbFechaEntrada.mnemonic");
		getLbFechaEntrada().setDisplayedMnemonic(mnemonicFechaEntrada.charAt(0));
		
		getLbFechaSalida().setText(textos.getString("pnDatosAlojamiento.lbFechaSalida"));
		String mnemonicFechaSalida = textos.getString("pnDatosAlojamiento.lbFechaSalida.mnemonic");
		getLbFechaSalida().setDisplayedMnemonic(mnemonicFechaSalida.charAt(0));
		
		getLbNumNoches().setText(textos.getString("pnDatosAlojamiento.lbNumNoches"));
		
		getLbNumPersonas().setText(textos.getString("pnDatosAlojamiento.lbNumPersonas"));
		String mnemonicNumPersonas = textos.getString("pnDatosAlojamiento.lbNumPersonas.mnemonic");
		getLbNumPersonas().setDisplayedMnemonic(mnemonicNumPersonas.charAt(0));
		
		getLbNumHabitaciones().setText(textos.getString("pnDatosAlojamiento.lbNumHabitaciones"));
		String mnemonicNumHabitaciones = textos.getString("pnDatosAlojamiento.lbNumHabitaciones.mnemonic");
		getLbNumHabitaciones().setDisplayedMnemonic(mnemonicNumHabitaciones.charAt(0));
		
		getLbPrecio().setText(textos.getString("pnDatosAlojamiento.lbPrecio"));
		
		getBtVolver().setText(textos.getString("pnDatosAlojamiento.btVolver"));
		String mnemonicVolver = textos.getString("pnDatosAlojamiento.btVolver.mnemonic");
		getBtVolver().setMnemonic(mnemonicVolver.charAt(0));
		
		getBtContinuar().setText(textos.getString("pnDatosAlojamiento.btContinuar"));
		String mnemonicContinuar = textos.getString("pnDatosAlojamiento.btContinuar.mnemonic");
		getBtContinuar().setMnemonic(mnemonicContinuar.charAt(0));
		
	}
	
	private void inicializarPanel() {
		getCmbxFechaEntrada().setModel(new DefaultComboBoxModel<String>(vP.getApp().getReservaAlojamiento().getFechasEntrada()));
		addFechaEntrada();
		getCmbxFechaSalida().setModel(new DefaultComboBoxModel<String>(vP.getApp().getReservaAlojamiento().getFechasSalida()));
		addFechaSalida();
		
		getTxtNumNoches().setText(String.valueOf(vP.getApp().getReservaAlojamiento().getNumNoches()));
		actualizarNoches();
		
		getSpNumPersonas().setValue(vP.getApp().getReservaAlojamiento().getNumPersonas());
		addNumPersonas();
		
		getSpNumPersonas().setModel(new SpinnerNumberModel(vP.getApp().getReservaAlojamiento().getNumPersonas(), 1, null, 1));
		
		getSpNumHabitaciones().setValue(vP.getApp().getReservaAlojamiento().getNumHabitaciones());
		addNumHabitaciones();

		actualizarPrecio();
	}
	
	private JLabel getLbAlojamiento() {
		if (lbAlojamiento == null) {
			lbAlojamiento = new JLabel();
			lbAlojamiento.setHorizontalAlignment(SwingConstants.CENTER);
			lbAlojamiento.setForeground(new Color(60, 94, 151));
			lbAlojamiento.setFont(new Font("Tahoma", Font.BOLD, 30));
			lbAlojamiento.setBounds(220, 40, 510, 35);
		}
		return lbAlojamiento;
	}
	
	private JLabel getLbFechaEntrada() {
		if (lbFechaEntrada == null) {
			lbFechaEntrada = new JLabel();
			lbFechaEntrada.setLabelFor(getCmbxFechaEntrada());
			lbFechaEntrada.setForeground(new Color(60, 94, 151));
			lbFechaEntrada.setFont(new Font("Tahoma", Font.BOLD, 16));
			lbFechaEntrada.setBounds(220, 120, 135, 35);
		}
		return lbFechaEntrada;
	}
	
	private JComboBox<String> getCmbxFechaEntrada() {
		if (cmbxFechaEntrada == null) {
			cmbxFechaEntrada = new JComboBox<String>();
			cmbxFechaEntrada.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					addFechaEntrada();
					actualizarFechasSalida();
					actualizarPrecio();
				}
			});
			cmbxFechaEntrada.setBounds(220, 160, 210, 35);
			cmbxFechaEntrada.setBackground(Color.WHITE);
			cmbxFechaEntrada.setForeground(new Color(60, 94, 151));
			cmbxFechaEntrada.setFont(new Font("Tahoma", Font.PLAIN, 14));
		}
		return cmbxFechaEntrada;
	}
	
	private void addFechaEntrada() {
		String fechaEntrada = (String) getCmbxFechaEntrada().getSelectedItem();
		vP.getApp().getReservaAlojamiento().setFechaEntrada(fechaEntrada);
		actualizarNoches();
	}
	
	private void actualizarFechasSalida(){
		getCmbxFechaSalida().setModel(new DefaultComboBoxModel<String>(vP.getApp().getReservaAlojamiento().getFechasSalida()));
		addFechaSalida();
	}
	
	private void actualizarPrecio() {
		double total = vP.getApp().getPrecioReservaAlojamientoFinal();
	    getTxtPrecio().setText(formatoMoneda(total));
		mostrarOfertaAplicada();
	}
	
	private String formatoMoneda(double valor) {
		NumberFormat nf = NumberFormat.getCurrencyInstance(localizacion);
		return nf.format(valor);
	}
	
	private JLabel getLbFechaSalida() {
		if (lbFechaSalida == null) {
			lbFechaSalida = new JLabel();
			lbFechaSalida.setLabelFor(getCmbxFechaSalida());
			lbFechaSalida.setForeground(new Color(60, 94, 151));
			lbFechaSalida.setFont(new Font("Tahoma", Font.BOLD, 16));
			lbFechaSalida.setBounds(520, 120, 135, 35);
		}
		return lbFechaSalida;
	}
	
	private JComboBox<String> getCmbxFechaSalida() {
		if (cmbxFechaSalida == null) {
			cmbxFechaSalida = new JComboBox<String>();
			cmbxFechaSalida.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					addFechaSalida();
					actualizarPrecio();
				}
			});
			cmbxFechaSalida.setBounds(520, 160, 210, 35);
			cmbxFechaSalida.setBackground(Color.WHITE);
			cmbxFechaSalida.setForeground(new Color(60, 94, 151));
			cmbxFechaSalida.setFont(new Font("Tahoma", Font.PLAIN, 14));
		}
		return cmbxFechaSalida;
	}
	
	private void addFechaSalida() {
		String fechaSalida = (String) getCmbxFechaSalida().getSelectedItem();
		vP.getApp().getReservaAlojamiento().setFechaSalida(fechaSalida);
		actualizarNoches();
	}
	
	private void actualizarNoches() {
		vP.getApp().getReservaAlojamiento().setNumNoches();
		int numNoches = vP.getApp().getReservaAlojamiento().getNumNoches();
		getTxtNumNoches().setText(String.valueOf(numNoches));
	}
	
	private JLabel getLbNumNoches() {
		if (lbNumNoches == null) {
			lbNumNoches = new JLabel();
			lbNumNoches.setForeground(new Color(60, 94, 151));
			lbNumNoches.setFont(new Font("Tahoma", Font.BOLD, 16));
			lbNumNoches.setBounds(220, 245, 210, 35);
		}
		return lbNumNoches;
	}
	
	private JTextField getTxtNumNoches() {
		if (txtNumNoches == null) {
			txtNumNoches = new JTextField();
			txtNumNoches.setEditable(false);
			txtNumNoches.setBackground(Color.WHITE);
			txtNumNoches.setForeground(new Color(60, 94, 151));
			txtNumNoches.setFont(new Font("Tahoma", Font.PLAIN, 16));
			txtNumNoches.setBounds(520, 245, 60, 35);
			txtNumNoches.setColumns(10);
		}
		return txtNumNoches;
	}
	
	private JLabel getLbNumPersonas() {
		if (lbNumPersonas == null) {
			lbNumPersonas = new JLabel();
			lbNumPersonas.setForeground(new Color(60, 94, 151));
			lbNumPersonas.setFont(new Font("Tahoma", Font.BOLD, 16));
			lbNumPersonas.setBounds(220, 330, 210, 35);
		}
		return lbNumPersonas;
	}
	
	private JSpinner getSpNumPersonas() {
		if (spNumPersonas == null) {
			spNumPersonas = new JSpinner();
			spNumPersonas.addChangeListener(new ChangeListener() {
				public void stateChanged(ChangeEvent e) {
					addNumPersonas();
					actualizarPrecio();
				}
			});
			spNumPersonas.setForeground(new Color(60, 94, 151));
			spNumPersonas.setFont(new Font("Tahoma", Font.PLAIN, 16));
			spNumPersonas.setBounds(520, 330, 60, 35);
		}
		return spNumPersonas;
	}
	
	private void addNumPersonas() {
		int numPersonas = (int) getSpNumPersonas().getValue();
		vP.getApp().getReservaAlojamiento().setNumPersonas(numPersonas);
		
		int minHabitaciones = vP.getApp().getReservaAlojamiento().getNumMinHabitaciones();
		int maxHabitaciones = vP.getApp().getReservaAlojamiento().getNumMaxHabitaciones();
		getSpNumHabitaciones().setModel(new SpinnerNumberModel(minHabitaciones, minHabitaciones, maxHabitaciones, 1));
		addNumHabitaciones();
	}
	
	private JLabel getLbNumHabitaciones() {
		if (lbNumHabitaciones == null) {
			lbNumHabitaciones = new JLabel();
			lbNumHabitaciones.setForeground(new Color(60, 94, 151));
			lbNumHabitaciones.setFont(new Font("Tahoma", Font.BOLD, 16));
			lbNumHabitaciones.setBounds(220, 415, 210, 35);
		}
		return lbNumHabitaciones;
	}
	
	private JSpinner getSpNumHabitaciones() {
		if (spNumHabitaciones == null) {
			spNumHabitaciones = new JSpinner();
			spNumHabitaciones.addChangeListener(new ChangeListener() {
				public void stateChanged(ChangeEvent e) {
					addNumHabitaciones();
					actualizarPrecio();
				}
			});
			spNumHabitaciones.setForeground(new Color(60, 94, 151));
			spNumHabitaciones.setFont(new Font("Tahoma", Font.PLAIN, 16));
			spNumHabitaciones.setBounds(520, 415, 60, 35);
		}
		return spNumHabitaciones;
	}
	
	private void addNumHabitaciones() {
		int numHabitaciones = (int) getSpNumHabitaciones().getValue();
		vP.getApp().getReservaAlojamiento().setNumHabitaciones(numHabitaciones);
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
	
	private JLabel getLbOferta() {
		if (lbOferta == null) {
			lbOferta = new JLabel();
			lbOferta.setHorizontalAlignment(SwingConstants.RIGHT);
			lbOferta.setForeground(new Color(240, 173, 51));
			lbOferta.setFont(new Font("Tahoma", Font.BOLD, 14));
			lbOferta.setBounds(325, 500, 255, 35);
		}
		return lbOferta;
	}
	
	private void mostrarOfertaAplicada() {
		if(vP.getApp().aplicaOferta() && 
			!vP.getApp().comprobarReservaAlojamientoVacia()) {
			
			String textoOferta = MessageFormat.format(textos.getString("pnDatosAlojamiento.lbOferta"),
					vP.getApp().getOferta());
			lbOferta.setText(textoOferta);
		}
		else
			lbOferta.setText("");
		
	}
	
	private JButton getBtVolver() {
		if (btVolver == null) {
			btVolver = new JButton();
			btVolver.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					reiniciarDatosReservaAlojamiento();
					cardLayout.show(parent, "pnAlojamiento");
				}
			});
			btVolver.setForeground(new Color(60, 94, 151));
			btVolver.setFont(new Font("Tahoma", Font.BOLD, 14));
			btVolver.setBackground(Color.WHITE);
			btVolver.setBounds(35, 500, 115, 37);
		}
		return btVolver;
	}
	
	private void reiniciarDatosReservaAlojamiento() {
		vP.getApp().reiniciarDatosReservaAlojamiento();
	}
	
	private JButton getBtContinuar() {
		if (btContinuar == null) {
			btContinuar = new JButton();
			btContinuar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					comprobarReservaVacia();
				}
			});
			btContinuar.setForeground(new Color(60, 94, 151));
			btContinuar.setFont(new Font("Tahoma", Font.BOLD, 14));
			btContinuar.setBackground(Color.WHITE);
			btContinuar.setBounds(800, 500, 115, 37);
		}
		return btContinuar;
	}
	
	private void comprobarReservaVacia() {
		if(vP.getApp().comprobarReservaAlojamientoVacia())
			JOptionPane.showMessageDialog(this,
											textos.getString("pnDatosAlojamiento.errorReserva"),
											textos.getString("pnDatosAlojamiento.errorReservaTitulo"),
											JOptionPane.ERROR_MESSAGE);
		else
			mostrarVentanaReservaExtra();
		
	}
	
	private void mostrarVentanaReservaExtra() {
		String codigoParque = vP.getApp().getReservaAlojamiento().getAlojamiento().getCodigoParque();
		vP.getApp().setCodigoParqueParquesFiltrado(codigoParque);
		vP.getApp().marcarReservaAlojamientoEnProceso(false);
		vP.getApp().marcarReservaAlojamientoFinalizada(true);
		cardLayout.show(parent, "pnReservaExtra");
	}
}
