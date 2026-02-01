package uo.cpm.modulo.ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.MessageFormat;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.DefaultCaret;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class PnCatalogoAlojamientos extends JPanel {

	private static final long serialVersionUID = 1L;
	
	private VentanaPrincipal vP;
	private Locale localizacion;
	private ResourceBundle textos;
	
	private CardLayout cardLayout;
	private JPanel parent;
	
	private JPanel pnNorte;
	private JLabel lbBuscador;
	private JTextField txtBuscador;
	private ProcesaBuscador pB = new ProcesaBuscador();
	
	private JPanel pnDerecho;
	private JLabel lbFiltros;
	private JPanel pnPrecio;
	private JLabel lbPrecio;
	private JSlider slPrecio;
	private GestionaPrecio gP = new GestionaPrecio();
	private JLabel lbPrecioEscogido;
	private JPanel pnTipoAlojamiento;
	private JLabel lbTipoAlojamiento;
	private JPanel pnChckbxTipoAlojamiento;
	private ProcesaFiltroTipoAlojamiento pFTA = new ProcesaFiltroTipoAlojamiento();
	
	private JPanel pnCentro;
	private JScrollPane scpnCatalogo;
	private JPanel pnAlojamientos;
	
	private JPanel pnSur;
	private JButton btVolver;

	public PnCatalogoAlojamientos(VentanaPrincipal vP, CardLayout cardLayout, JPanel parent) {
		
		addComponentListener(new ComponentAdapter() {
			@Override
			public void componentShown(ComponentEvent e) {
				vP.setResizable(true);
				addAlojamientos();
				limpiarFiltros();
				getScpnCatalogo().repaint();
				getScpnCatalogo().validate();
			}
		});
		
		this.vP = vP;
		this.localizacion = Locale.getDefault(Locale.Category.FORMAT);
		this.textos = ResourceBundle.getBundle("rcs/textos",localizacion);
		
		this.cardLayout = cardLayout;
		this.parent = parent;
		
		this.setBackground(new Color(237, 248, 255));
		this.setBorder(new EmptyBorder(5, 5, 5, 5));
		this.setLayout(new BorderLayout(0, 0));
		this.setBounds(100, 100, 950, 620);
		
		add(getPnNorte(), BorderLayout.NORTH);
		add(getPnDerecho(), BorderLayout.EAST);
		add(getPnCentro(), BorderLayout.CENTER);
		add(getPnSur(), BorderLayout.SOUTH);
		
		localizar();

	}
	
	private void localizar() {	
		
		getLbBuscador().setText(textos.getString("pnCatalogoAlojamientos.lbBuscador"));
		String mnemonicBuscador = textos.getString("pnCatalogoAlojamientos.lbBuscador.mnemonic");
		getLbBuscador().setDisplayedMnemonic(mnemonicBuscador.charAt(0));
		
		getLbFiltros().setText(textos.getString("pnCatalogoAlojamientos.lbFiltros"));
		
		getLbPrecio().setText(textos.getString("pnCatalogoAlojamientos.lbPrecio"));
		
		getLbTipoAlojamiento().setText(textos.getString("pnCatalogoAlojamientos.lbTipoAlojamiento"));
		
		getBtVolver().setText(textos.getString("pnCatalogoAlojamientos.btVolver"));
		String mnemonicVolver = textos.getString("pnCatalogoAlojamientos.btVolver.mnemonic");
		getBtVolver().setMnemonic(mnemonicVolver.charAt(0));
		
	}
	
	
	/** ZONA DE BUSCADOR - FILTRAR POR PAIS **/
	
	private JPanel getPnNorte() {
		if (pnNorte == null) {
			pnNorte = new JPanel();
			pnNorte.setBackground(new Color(237, 248, 255));
			pnNorte.setLayout(new GridLayout(0, 1, 0, 0));
			pnNorte.add(getLbBuscador());
			pnNorte.add(getTxtBuscador());
		}
		return pnNorte;
	}
	
	private JLabel getLbBuscador() {
		if (lbBuscador == null) {
			lbBuscador = new JLabel();
			lbBuscador.setLabelFor(getTxtBuscador());
			lbBuscador.setFont(new Font("Tahoma", Font.BOLD, 14));
			lbBuscador.setForeground(new Color(60, 94, 151));
		}
		return lbBuscador;
	}
	
	private JTextField getTxtBuscador() {
		if (txtBuscador == null) {
			txtBuscador = new JTextField();
			txtBuscador.setColumns(10);
			txtBuscador.getDocument().addDocumentListener(pB);
		}
		return txtBuscador;
	}
	
	private class ProcesaBuscador implements DocumentListener{
		@Override
        public void insertUpdate(DocumentEvent e) {
			String nombre = getTxtBuscador().getText();
			vP.getApp().setNombreAlojamientosFiltrado(nombre);
			
			addAlojamientos();
			getScpnCatalogo().repaint();
			getScpnCatalogo().validate();
        }

        @Override
        public void removeUpdate(DocumentEvent e) {
        	String nombre = getTxtBuscador().getText();
        	vP.getApp().setNombreAlojamientosFiltrado(nombre);
			
			addAlojamientos();
			getScpnCatalogo().repaint();
			getScpnCatalogo().validate();
        }

        @Override
        public void changedUpdate(DocumentEvent e) {}
	}
	
	
	/** ZONA DE FILTROS **/
	
	private JPanel getPnDerecho() {
		if (pnDerecho == null) {
			pnDerecho = new JPanel();
			pnDerecho.setBackground(new Color(237, 248, 255));
			pnDerecho.setLayout(new GridLayout(4, 1, 0, 0));
			pnDerecho.add(getLbFiltros());
			pnDerecho.add(getPnPrecio());
			pnDerecho.add(getPnTipoAlojamiento());
		}
		return pnDerecho;
	}
	
	private JLabel getLbFiltros() {
		if (lbFiltros == null) {
			lbFiltros = new JLabel();
			lbFiltros.setHorizontalAlignment(SwingConstants.CENTER);
			lbFiltros.setFont(new Font("Tahoma", Font.BOLD, 20));
			lbFiltros.setForeground(new Color(60, 94, 151));
		}
		return lbFiltros;
	}
	
	private JPanel getPnPrecio() {
		if (pnPrecio == null) {
			pnPrecio = new JPanel();
			pnPrecio.setBackground(new Color(237, 248, 255));
			pnPrecio.setLayout(new GridLayout(3, 1, 0, 0));
			pnPrecio.add(getLbPrecio());
			pnPrecio.add(getSlPrecio());
			pnPrecio.add(getLbPrecioEscogido());
		}
		return pnPrecio;
	}
	
	private JLabel getLbPrecio() {
		if (lbPrecio == null) {
			lbPrecio = new JLabel();
			lbPrecio.setFont(new Font("Tahoma", Font.BOLD, 14));
			lbPrecio.setForeground(new Color(60, 94, 151));
		}
		return lbPrecio;
	}
	
	private JSlider getSlPrecio() {
		if (slPrecio == null) {
			slPrecio = new JSlider();
			slPrecio.addChangeListener(gP);
			slPrecio.setForeground(new Color(60, 94, 151));
			slPrecio.setPaintTicks(true);
			slPrecio.setPaintLabels(true);
			int minValue = vP.getApp().getMinPrecioAlojamientos();
			int maxValue = vP.getApp().getMaxPrecioAlojamientos();
			slPrecio.setMinimum(minValue);
			slPrecio.setMaximum(maxValue);
			slPrecio.setValue(maxValue);
			slPrecio.setMajorTickSpacing(maxValue/4);
			slPrecio.setMinorTickSpacing(maxValue/20);
		}
		return slPrecio;
	}
	
	private class GestionaPrecio implements ChangeListener{
		@Override
		public void stateChanged(ChangeEvent e) {
			vP.getApp().setMaxPrecioAlojamientosFiltrado(slPrecio.getValue());
			pintaYCambiaPrecio();
			
			addAlojamientos();
			getScpnCatalogo().repaint();
			getScpnCatalogo().validate();
		}
		
	}
	
	private void pintaYCambiaPrecio() {
		int value = getSlPrecio().getValue();
		int min = getSlPrecio().getMinimum();
		getLbPrecioEscogido().setText(formatoMoneda(min) + " - " + formatoMoneda(value));
	}
	
	private String formatoMoneda(int valor) {
		NumberFormat nf = NumberFormat.getCurrencyInstance(localizacion);
		return nf.format(valor);
	}
	
	private JLabel getLbPrecioEscogido() {
		if (lbPrecioEscogido == null) {
			lbPrecioEscogido = new JLabel();
			lbPrecioEscogido.setFont(new Font("Tahoma", Font.BOLD, 14));
			lbPrecioEscogido.setForeground(new Color(60, 94, 151));
			lbPrecioEscogido.setHorizontalAlignment(SwingConstants.CENTER);
			
			pintaYCambiaPrecio();
		}
		return lbPrecioEscogido;
	}
	
	private JPanel getPnTipoAlojamiento() {
		if (pnTipoAlojamiento == null) {
			pnTipoAlojamiento = new JPanel();
			pnTipoAlojamiento.setBackground(new Color(237, 248, 255));
			pnTipoAlojamiento.setLayout(new BorderLayout(0, 0));
			pnTipoAlojamiento.add(getLbTipoAlojamiento(), BorderLayout.NORTH);
			pnTipoAlojamiento.add(getPnChckbxTipoAlojamiento());
		}
		return pnTipoAlojamiento;
	}
	
	private JLabel getLbTipoAlojamiento() {
		if (lbTipoAlojamiento == null) {
			lbTipoAlojamiento = new JLabel();
			lbTipoAlojamiento.setFont(new Font("Tahoma", Font.BOLD, 14));
			lbTipoAlojamiento.setForeground(new Color(60, 94, 151));
		}
		return lbTipoAlojamiento;
	}
	
	private JPanel getPnChckbxTipoAlojamiento() {
		if (pnChckbxTipoAlojamiento == null) {
			pnChckbxTipoAlojamiento = new JPanel();
			pnChckbxTipoAlojamiento.setBackground(new Color(237, 248, 255));
			pnChckbxTipoAlojamiento.setLayout(new GridLayout(4, 1, 0, 0));
			
			addTiposAlojamiento();
		}
		return pnChckbxTipoAlojamiento;
	}
	
	private void addTiposAlojamiento() {
		for(int i = 0; i < vP.getApp().getTiposAlojamientosDisponibles().length; i++) {
			String tipo = vP.getApp().getTiposAlojamientosDisponibles()[i];
			getPnChckbxTipoAlojamiento().add(nuevoChckbxTipoAlojamiento(tipo));
		}
	}
	
	private JCheckBox nuevoChckbxTipoAlojamiento(String tipo) {
		JCheckBox chckbxTipo = new JCheckBox(tipo);
		chckbxTipo.setFont(new Font("Tahoma", Font.PLAIN, 14));
		chckbxTipo.setForeground(new Color(60, 94, 151));
		chckbxTipo.addActionListener(pFTA);
		return chckbxTipo;
	}
	
	private class ProcesaFiltroTipoAlojamiento implements ActionListener{

		@Override
		public void actionPerformed(ActionEvent e) {
			setTiposAlojamientosFiltrados();
			
			addAlojamientos();
			getScpnCatalogo().repaint();
			getScpnCatalogo().validate();
		}
		
	}
	
	private void setTiposAlojamientosFiltrados() {
		String tipos = "";
		for(int i = 0; i<getPnChckbxTipoAlojamiento().getComponentCount(); i++) {
			Component component = getPnChckbxTipoAlojamiento().getComponent(i);
			if (component instanceof JCheckBox) {
                JCheckBox checkBox = (JCheckBox) component;
                if (checkBox.isSelected())
                	tipos = tipos + "-" + checkBox.getText();
            }
		}
		vP.getApp().setTiposAlojamientosFiltrados(tipos);
	}
	
	private void limpiarFiltros() {
		getTxtBuscador().setText("");
		
		int maxValue = vP.getApp().getMaxPrecioAlojamientos();
		getSlPrecio().setValue(maxValue);
		getSlPrecio().repaint();
		getSlPrecio().validate();
		pintaYCambiaPrecio();
		
		getPnChckbxTipoAlojamiento().removeAll();
		addTiposAlojamiento();
		
		getPnChckbxTipoAlojamiento().repaint();
		getPnChckbxTipoAlojamiento().validate();
	}
	
	
	/** ZONA DE CATÁLOGO **/
	
	private JPanel getPnCentro() {
		if (pnCentro == null) {
			pnCentro = new JPanel();
			pnCentro.setBackground(new Color(237, 248, 255));
			pnCentro.setLayout(new BorderLayout(0, 0));
			pnCentro.add(getScpnCatalogo(), BorderLayout.CENTER);
		}
		return pnCentro;
	}
	
	private JScrollPane getScpnCatalogo() {
		if (scpnCatalogo == null) {
			scpnCatalogo = new JScrollPane();
			scpnCatalogo.setViewportView(getPnAlojamientos());
		}
		return scpnCatalogo;
	}
	
	private JPanel getPnAlojamientos() {
		if (pnAlojamientos == null) {
			pnAlojamientos = new JPanel();
			pnAlojamientos.setBackground(new Color(237, 248, 255));
			pnAlojamientos.setLayout(new BoxLayout(pnAlojamientos, BoxLayout.Y_AXIS));
			
			addAlojamientos();
			getScpnCatalogo().repaint();
			getScpnCatalogo().validate();
		}
		return pnAlojamientos;
	}
	
	private void addAlojamientos() {
		getPnAlojamientos().removeAll();
		
		for (int j = 0; j < vP.getApp().getNumAlojamientos(); j++) {
			
			final int i = j;
			
			// Panel por cada alojamiento para añadir al ScrollPanel con BoxLayout para que la imagen y el texto se añadan en el eje X
			JPanel pnAlojamiento = new JPanel();
			pnAlojamiento.setLayout(new BoxLayout(pnAlojamiento, BoxLayout.X_AXIS));
			
			// JLabel para la imagen de cada alojamiento
			JLabel lbImagen = new JLabel();
			setImagenAdaptada(lbImagen, vP.getApp().getAlojamiento(i).getImagen());
			pnAlojamiento.add(lbImagen);
			
			// Panel de información sobre el alojamiento
			JPanel pnInformacion = new JPanel();
			pnInformacion.setLayout(new BorderLayout(0, 0));
			pnInformacion.setBackground(new Color(237, 248, 255));
			addInformacion(i, pnInformacion);
			pnInformacion.setBorder(BorderFactory.createCompoundBorder(new EmptyBorder(7, 7, 7, 7), pnInformacion.getBorder()));
			pnAlojamiento.add(pnInformacion);
			
			// Panel del alojamiento alineado a la izquierda y con bordes para separar los diferentes paneles
			pnAlojamiento.setAlignmentX(JLabel.LEFT_ALIGNMENT);
			pnAlojamiento.setBorder(BorderFactory.createCompoundBorder(new EmptyBorder(7, 5, 7, 5), pnAlojamiento.getBorder()));
			pnAlojamiento.setBackground(new Color(237, 248, 255));
			
			// Cambiar tamaño del panel del alojamiento para que tenga siempre una misma altura
			pnAlojamiento.setMaximumSize(new Dimension(Integer.MAX_VALUE, 220));
			
			// Añadir el panel del alojamiento al panel genérico
			getPnAlojamientos().add(pnAlojamiento);
			getPnAlojamientos().setBackground(new Color(237, 248, 255));
			
		}
		
		getPnAlojamientos().repaint();
		getPnAlojamientos().validate();
		
	}
	
	private void setImagenAdaptada(JLabel label, String rutaImagen) {
		Image imgOriginal = new ImageIcon(getClass().getResource(rutaImagen)).getImage();
		Image imgEscalada = imgOriginal.getScaledInstance(275, 205, Image.SCALE_SMOOTH);
		label.setIcon(new ImageIcon(imgEscalada));
	}
	
	private void addInformacion(int i, JPanel panel) {
		JTextArea txtInformacion = new JTextArea();
		
		String informacion = vP.getApp().getAlojamiento(i).getInformacionBasica();
		txtInformacion.setText(informacion);
		
		txtInformacion.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtInformacion.setBackground(Color.WHITE);
		txtInformacion.setForeground(new Color(60, 94, 151));
		txtInformacion.setEditable(false);
		
		DefaultCaret caret=new DefaultCaret();
        caret.setUpdatePolicy(DefaultCaret.NEVER_UPDATE); // Evitar el scroll hacia abajo
        txtInformacion.setCaret(caret);
        
        if (vP.getApp().getAlojamiento(i).isEnOferta()) {
        	String textoOferta = MessageFormat.format(textos.getString("pnCatalogoAlojamientos.lbOferta"), vP.getApp().getOferta());
        	JLabel lbOferta = new JLabel(textoOferta);
        	lbOferta.setIcon(new ImageIcon(PnCatalogoAlojamientos.class.getResource("/img/warning.png")));
        	lbOferta.setFont(new Font("Tahoma", Font.BOLD, 14));
        	lbOferta.setHorizontalAlignment(SwingConstants.LEFT);
        	panel.setBackground(new Color(255, 238, 181));
        	panel.add(lbOferta, BorderLayout.NORTH);
        }
        
        // Botón para seleccionar el alojamiento
     	JButton btSeleccionar = new JButton();
     	btSeleccionar.setBackground(Color.WHITE);
     	btSeleccionar.setForeground(new Color(60, 94, 151));
     	btSeleccionar.setFont(new Font("Tahoma", Font.BOLD, 14));
     	btSeleccionar.setText(textos.getString("pnCatalogoAlojamientos.btSeleccionar"));
     	btSeleccionar.addActionListener(new ActionListener() {
     		public void actionPerformed(ActionEvent e) {
     			seleccionarAlojamiento(i);
     		}
     	});
     	btSeleccionar.setPreferredSize(new Dimension(100, 37));
     	panel.add(btSeleccionar, BorderLayout.SOUTH);
        
        panel.add(txtInformacion, BorderLayout.CENTER);
	}
	
	private void seleccionarAlojamiento(int i) {
		vP.getApp().setAlojamientoEscogido(vP.getApp().getAlojamiento(i));
		vP.setResizable(false);
		vP.setBounds(100, 100, 950, 620);
		vP.setLocationRelativeTo(null);
		cardLayout.show(parent, "pnAlojamiento");
	}
	
	
	/** ZONA SUR **/
	
	private JPanel getPnSur() {
		if (pnSur == null) {
			pnSur = new JPanel();
			pnSur.setBackground(new Color(237, 248, 255));
			pnSur.setLayout(new GridLayout(1, 1, 0, 0));
			pnSur.add(getBtVolver());
		}
		return pnSur;
	}
	
	private JButton getBtVolver() {
		if (btVolver == null) {
			btVolver = new JButton();
			btVolver.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					vP.getApp().marcarReservaAlojamientoEnProceso(false);
					vP.getApp().eliminarReservaAlojamiento();
					vP.setResizable(false);
					vP.setBounds(100, 100, 950, 620);
					vP.setLocationRelativeTo(null);
					vP.habilitarMnitAlojamiento(true);
					if(vP.getApp().hayReservaParque())
						cardLayout.show(parent, "pnReservaExtra");
					else
						cardLayout.show(parent, "pnInicio");
				}
			});
			btVolver.setBackground(Color.WHITE);
			btVolver.setForeground(new Color(60, 94, 151));
			btVolver.setFont(new Font("Tahoma", Font.BOLD, 14));
			btVolver.setPreferredSize(new Dimension(100, 37));
		}
		return btVolver;
	}

}
