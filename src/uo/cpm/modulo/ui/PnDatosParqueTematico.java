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

public class PnDatosParqueTematico extends JPanel {

	private static final long serialVersionUID = 1L;
	
	private VentanaPrincipal vP;
	private Locale localizacion;
	private ResourceBundle textos;
	
	private CardLayout cardLayout;
	private JPanel parent;
	
	private JLabel lbParque;
	private JLabel lbFechaInicio;
	private JComboBox<String> cmbxFechaInicio;
	private JLabel lbFechaFin;
	private JComboBox<String> cmbxFechaFin;
	private JLabel lbNumDias;
	private JTextField txtNumDias;
	private JLabel lbNumAdultos;
	private JSpinner spNumAdultos;
	private JLabel lbNumNinos;
	private JSpinner spNumNinos;
	private JLabel lbPrecio;
	private JTextField txtPrecio;
	private JButton btVolver;
	private JButton btContinuar;
	private JLabel lbOferta;

	public PnDatosParqueTematico(VentanaPrincipal vP, CardLayout cardLayout, JPanel parent) {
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
		
		add(getLbParque());
		add(getLbFechaInicio());
		add(getCmbxFechaInicio());
		add(getLbFechaFin());
		add(getCmbxFechaFin());
		add(getLbNumDias());
		add(getTxtNumDias());
		add(getLbNumAdultos());
		add(getSpNumAdultos());
		add(getLbNumNinos());
		add(getSpNumNinos());
		add(getLbPrecio());
		add(getTxtPrecio());
		add(getBtVolver());
		add(getBtContinuar());
		add(getLbOferta());

	}
	
	private void localizar() {
		
		String parque = MessageFormat.format(
									textos.getString("pnDatosParqueT.lbParque"),
									vP.getApp().getParqueTematicoEscogido().getDenominacion());
		getLbParque().setText(parque);
		
		getLbFechaInicio().setText(textos.getString("pnDatosParqueT.lbFechaInicio"));
		String mnemonicFechaInicio = textos.getString("pnDatosParqueT.lbFechaInicio.mnemonic");
		getLbFechaInicio().setDisplayedMnemonic(mnemonicFechaInicio.charAt(0));
		
		getLbFechaFin().setText(textos.getString("pnDatosParqueT.lbFechaFin"));
		String mnemonicFechaFin = textos.getString("pnDatosParqueT.lbFechaFin.mnemonic");
		getLbFechaFin().setDisplayedMnemonic(mnemonicFechaFin.charAt(0));
		
		getLbNumDias().setText(textos.getString("pnDatosParqueT.lbNumDias"));
		
		getLbNumAdultos().setText(textos.getString("pnDatosParqueT.lbNumAdultos"));
		String mnemonicNumAdultos = textos.getString("pnDatosParqueT.lbNumAdultos.mnemonic");
		getLbNumAdultos().setDisplayedMnemonic(mnemonicNumAdultos.charAt(0));
		
		getLbNumNinos().setText(textos.getString("pnDatosParqueT.lbNumNinos"));
		String mnemonicNumNinos = textos.getString("pnDatosParqueT.lbNumNinos.mnemonic");
		getLbNumNinos().setDisplayedMnemonic(mnemonicNumNinos.charAt(0));
		
		getLbPrecio().setText(textos.getString("pnDatosParqueT.lbPrecio"));
		
		getBtVolver().setText(textos.getString("pnDatosParqueT.btVolver"));
		String mnemonicVolver = textos.getString("pnDatosParqueT.btVolver.mnemonic");
		getBtVolver().setMnemonic(mnemonicVolver.charAt(0));
		
		getBtContinuar().setText(textos.getString("pnDatosParqueT.btContinuar"));
		String mnemonicContinuar = textos.getString("pnDatosParqueT.btContinuar.mnemonic");
		getBtContinuar().setMnemonic(mnemonicContinuar.charAt(0));
		
	}
	
	private void inicializarPanel() {
		getCmbxFechaInicio().setModel(new DefaultComboBoxModel<String>(vP.getApp().getReservaParque().getFechasInicio()));
		addFechaInicio();
		getCmbxFechaFin().setModel(new DefaultComboBoxModel<String>(vP.getApp().getReservaParque().getFechasFin()));
		addFechaFin();
		
		getTxtNumDias().setText(String.valueOf(vP.getApp().getReservaParque().getNumDias()));
		actualizarDias();
		
		getSpNumAdultos().setValue(vP.getApp().getReservaParque().getNumAdultos());
		addNumAdultos();
		
		getSpNumNinos().setValue(vP.getApp().getReservaParque().getNumNinos());
		addNumNinos();

		actualizarPrecio();
	}
	
	private JLabel getLbParque() {
		if (lbParque == null) {
			lbParque = new JLabel();
			lbParque.setHorizontalAlignment(SwingConstants.CENTER);
			lbParque.setForeground(new Color(60, 94, 151));
			lbParque.setFont(new Font("Tahoma", Font.BOLD, 30));
			lbParque.setBounds(220, 40, 510, 35);
		}
		return lbParque;
	}
	
	private JLabel getLbFechaInicio() {
		if (lbFechaInicio == null) {
			lbFechaInicio = new JLabel();
			lbFechaInicio.setLabelFor(getCmbxFechaInicio());
			lbFechaInicio.setForeground(new Color(60, 94, 151));
			lbFechaInicio.setFont(new Font("Tahoma", Font.BOLD, 16));
			lbFechaInicio.setBounds(220, 120, 135, 35);
		}
		return lbFechaInicio;
	}
	
	private JComboBox<String> getCmbxFechaInicio() {
		if (cmbxFechaInicio == null) {
			cmbxFechaInicio = new JComboBox<String>();
			cmbxFechaInicio.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					addFechaInicio();
					actualizarFechasSalida();
					actualizarPrecio();
				}
			});
			cmbxFechaInicio.setBounds(220, 160, 210, 35);
			cmbxFechaInicio.setBackground(Color.WHITE);
			cmbxFechaInicio.setForeground(new Color(60, 94, 151));
			cmbxFechaInicio.setFont(new Font("Tahoma", Font.PLAIN, 14));
		}
		return cmbxFechaInicio;
	}
	
	private void addFechaInicio() {
		String fechaInicio = (String) getCmbxFechaInicio().getSelectedItem();
		vP.getApp().getReservaParque().setFechaInicio(fechaInicio);
		actualizarDias();
	}
	
	private void actualizarFechasSalida(){
		getCmbxFechaFin().setModel(new DefaultComboBoxModel<String>(vP.getApp().getReservaParque().getFechasFin()));
		addFechaFin();
	}
	
	private void actualizarPrecio() {
		double total = vP.getApp().getPrecioReservaParqueFinal();
	    getTxtPrecio().setText(formatoMoneda(total));
		mostrarOfertaAplicada();
	}
	
	private String formatoMoneda(double valor) {
		NumberFormat nf = NumberFormat.getCurrencyInstance(localizacion);
		return nf.format(valor);
	}
	
	private JLabel getLbFechaFin() {
		if (lbFechaFin == null) {
			lbFechaFin = new JLabel();
			lbFechaFin.setLabelFor(getCmbxFechaFin());
			lbFechaFin.setForeground(new Color(60, 94, 151));
			lbFechaFin.setFont(new Font("Tahoma", Font.BOLD, 16));
			lbFechaFin.setBounds(520, 120, 135, 35);
		}
		return lbFechaFin;
	}
	
	private JComboBox<String> getCmbxFechaFin() {
		if (cmbxFechaFin == null) {
			cmbxFechaFin = new JComboBox<String>();
			cmbxFechaFin.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					addFechaFin();
					actualizarPrecio();
				}
			});
			cmbxFechaFin.setBounds(520, 160, 210, 35);
			cmbxFechaFin.setBackground(Color.WHITE);
			cmbxFechaFin.setForeground(new Color(60, 94, 151));
			cmbxFechaFin.setFont(new Font("Tahoma", Font.PLAIN, 14));
		}
		return cmbxFechaFin;
	}
	
	private void addFechaFin() {
		String fechaFin = (String) getCmbxFechaFin().getSelectedItem();
		vP.getApp().getReservaParque().setFechaFin(fechaFin);
		actualizarDias();
	}
	
	private void actualizarDias() {
		vP.getApp().getReservaParque().setNumDias();
		int numDias = vP.getApp().getReservaParque().getNumDias();
		getTxtNumDias().setText(String.valueOf(numDias));
	}
	
	private JLabel getLbNumDias() {
		if (lbNumDias == null) {
			lbNumDias = new JLabel();
			lbNumDias.setForeground(new Color(60, 94, 151));
			lbNumDias.setFont(new Font("Tahoma", Font.BOLD, 16));
			lbNumDias.setBounds(220, 245, 210, 35);
		}
		return lbNumDias;
	}
	
	private JTextField getTxtNumDias() {
		if (txtNumDias == null) {
			txtNumDias = new JTextField();
			txtNumDias.setEditable(false);
			txtNumDias.setBackground(Color.WHITE);
			txtNumDias.setForeground(new Color(60, 94, 151));
			txtNumDias.setFont(new Font("Tahoma", Font.PLAIN, 16));
			txtNumDias.setBounds(520, 245, 60, 35);
			txtNumDias.setColumns(10);
		}
		return txtNumDias;
	}
	
	private JLabel getLbNumAdultos() {
		if (lbNumAdultos == null) {
			lbNumAdultos = new JLabel();
			lbNumAdultos.setForeground(new Color(60, 94, 151));
			lbNumAdultos.setFont(new Font("Tahoma", Font.BOLD, 16));
			lbNumAdultos.setBounds(220, 330, 210, 35);
		}
		return lbNumAdultos;
	}
	
	private JSpinner getSpNumAdultos() {
		if (spNumAdultos == null) {
			spNumAdultos = new JSpinner();
			spNumAdultos.addChangeListener(new ChangeListener() {
				public void stateChanged(ChangeEvent e) {
					addNumAdultos();
					actualizarPrecio();
				}
			});
			spNumAdultos.setForeground(new Color(60, 94, 151));
			spNumAdultos.setFont(new Font("Tahoma", Font.PLAIN, 16));
			spNumAdultos.setModel(new SpinnerNumberModel(0, 0, null, 1));
			spNumAdultos.setBounds(520, 330, 60, 35);
		}
		return spNumAdultos;
	}
	
	private void addNumAdultos() {
		int numAdultos = (int) getSpNumAdultos().getValue();
		vP.getApp().getReservaParque().setNumAdultos(numAdultos);
	}
	
	private JLabel getLbNumNinos() {
		if (lbNumNinos == null) {
			lbNumNinos = new JLabel();
			lbNumNinos.setForeground(new Color(60, 94, 151));
			lbNumNinos.setFont(new Font("Tahoma", Font.BOLD, 16));
			lbNumNinos.setBounds(220, 415, 210, 35);
		}
		return lbNumNinos;
	}
	
	private JSpinner getSpNumNinos() {
		if (spNumNinos == null) {
			spNumNinos = new JSpinner();
			spNumNinos.addChangeListener(new ChangeListener() {
				public void stateChanged(ChangeEvent e) {
					addNumNinos();
					actualizarPrecio();
				}
			});
			spNumNinos.setForeground(new Color(60, 94, 151));
			spNumNinos.setFont(new Font("Tahoma", Font.PLAIN, 16));
			spNumNinos.setModel(new SpinnerNumberModel(0, 0, null, 1));
			spNumNinos.setBounds(520, 415, 60, 35);
		}
		return spNumNinos;
	}
	
	private void addNumNinos() {
		int numNinos = (int) getSpNumNinos().getValue();
		vP.getApp().getReservaParque().setNumNinos(numNinos);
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
			!vP.getApp().comprobarReservaParqueVacia()) {
			
			String textoOferta = MessageFormat.format(textos.getString("pnDatosParqueT.lbOferta"),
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
					reiniciarDatosReservaParque();
					cardLayout.show(parent, "pnParqueT");
				}
			});
			btVolver.setForeground(new Color(60, 94, 151));
			btVolver.setFont(new Font("Tahoma", Font.BOLD, 14));
			btVolver.setBackground(Color.WHITE);
			btVolver.setBounds(35, 500, 115, 37);
		}
		return btVolver;
	}
	
	private void reiniciarDatosReservaParque() {
		vP.getApp().reiniciarDatosReservaParque();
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
		if(vP.getApp().comprobarReservaParqueVacia())
			JOptionPane.showMessageDialog(this,
											textos.getString("pnDatosParqueT.errorReserva"),
											textos.getString("pnDatosParqueT.errorReservaTitulo"),
											JOptionPane.ERROR_MESSAGE);
		else
			mostrarVentanaReservaExtra();
		
	}
	
	private void mostrarVentanaReservaExtra() {
		String codigoParque = vP.getApp().getReservaParque().getParque().getCodigoParque();
		vP.getApp().setCodigoParqueAlojamientosFiltrado(codigoParque);
		vP.getApp().marcarReservaParqueEnProceso(false);
		vP.getApp().marcarReservaParqueFinalizada(true);
		cardLayout.show(parent, "pnReservaExtra");
	}

}
