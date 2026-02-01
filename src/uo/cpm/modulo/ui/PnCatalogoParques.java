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
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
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

public class PnCatalogoParques extends JPanel {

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
	private JPanel pnPaises;
	private JLabel lbPais;
	private JPanel pnChckbxPaises;
	private ProcesaFiltroPaises pFP = new ProcesaFiltroPaises();
	
	private JPanel pnCentro;
	private JScrollPane scpnCatalogo;
	private JPanel pnParques;
	
	private JPanel pnSur;
	private JButton btVolver;
	
	public PnCatalogoParques(VentanaPrincipal vP, CardLayout cardLayout, JPanel parent) {
		
		addComponentListener(new ComponentAdapter() {
			@Override
			public void componentShown(ComponentEvent e) {
				vP.setResizable(true);
				addParques();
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
		
		getLbBuscador().setText(textos.getString("pnCatalogoParques.lbBuscador"));
		String mnemonicBuscador = textos.getString("pnCatalogoParques.lbBuscador.mnemonic");
		getLbBuscador().setDisplayedMnemonic(mnemonicBuscador.charAt(0));
		
		getLbFiltros().setText(textos.getString("pnCatalogoParques.lbFiltros"));
		
		getLbPrecio().setText(textos.getString("pnCatalogoParques.lbPrecio"));
		
		getLbPais().setText(textos.getString("pnCatalogoParques.lbPais"));
		
		getBtVolver().setText(textos.getString("pnCatalogoParques.btVolver"));
		String mnemonicVolver = textos.getString("pnCatalogoParques.btVolver.mnemonic");
		getBtVolver().setMnemonic(mnemonicVolver.charAt(0));
		
	}

	
	/** ZONA DE BUSCADOR - FILTRAR POR NOMBRE **/
	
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
			vP.getApp().setNombreParquesFiltrado(nombre);
			
			addParques();
			getScpnCatalogo().repaint();
			getScpnCatalogo().validate();
        }

        @Override
        public void removeUpdate(DocumentEvent e) {
        	String nombre = getTxtBuscador().getText();
        	vP.getApp().setNombreParquesFiltrado(nombre);
			
			addParques();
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
			pnDerecho.add(getPnPaises());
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
			int minValue = vP.getApp().getMinPrecioAdultosParques();
			int maxValue = vP.getApp().getMaxPrecioAdultosParques();
			slPrecio.setMinimum(minValue);
			slPrecio.setMaximum(maxValue);
			slPrecio.setValue(maxValue);
			slPrecio.setMajorTickSpacing(maxValue/7);
			slPrecio.setMinorTickSpacing(maxValue/21);
		}
		return slPrecio;
	}
	
	private class GestionaPrecio implements ChangeListener{
		@Override
		public void stateChanged(ChangeEvent e) {
			vP.getApp().setMaxPrecioAdultosParquesFiltrado(slPrecio.getValue());
			pintaYCambiaPrecio();
			
			addParques();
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
			lbPrecioEscogido = new JLabel("");
			lbPrecioEscogido.setFont(new Font("Tahoma", Font.BOLD, 14));
			lbPrecioEscogido.setForeground(new Color(60, 94, 151));
			lbPrecioEscogido.setHorizontalAlignment(SwingConstants.CENTER);
			
			pintaYCambiaPrecio();
		}
		return lbPrecioEscogido;
	}
	
	private JPanel getPnPaises() {
		if (pnPaises == null) {
			pnPaises = new JPanel();
			pnPaises.setBackground(new Color(237, 248, 255));
			pnPaises.setLayout(new BorderLayout(0, 0));
			pnPaises.add(getLbPais(), BorderLayout.NORTH);
			pnPaises.add(getPnChckbxPaises());
		}
		return pnPaises;
	}
	
	private JLabel getLbPais() {
		if (lbPais == null) {
			lbPais = new JLabel();
			lbPais.setFont(new Font("Tahoma", Font.BOLD, 14));
			lbPais.setForeground(new Color(60, 94, 151));
		}
		return lbPais;
	}
	
	private JPanel getPnChckbxPaises() {
		if (pnChckbxPaises == null) {
			pnChckbxPaises = new JPanel();
			pnChckbxPaises.setBackground(new Color(237, 248, 255));
			pnChckbxPaises.setLayout(new GridLayout(0, 1, 0, 0));
			
			addPaises();
		}
		return pnChckbxPaises;
	}
	
	private void addPaises() {
		for(int i = 0; i < vP.getApp().getPaisesParquesDisponibles().length; i++) {
			String pais = vP.getApp().getPaisesParquesDisponibles()[i];
			getPnChckbxPaises().add(nuevoChckbxPais(pais));
		}
	}
	
	private JCheckBox nuevoChckbxPais(String pais) {
		JCheckBox chckbxPais = new JCheckBox(pais);
		chckbxPais.setFont(new Font("Tahoma", Font.PLAIN, 14));
		chckbxPais.setForeground(new Color(60, 94, 151));
		chckbxPais.addActionListener(pFP);
		return chckbxPais;
	}
	
	private class ProcesaFiltroPaises implements ActionListener{

		@Override
		public void actionPerformed(ActionEvent e) {
			setPaisesFiltrados();
			
			addParques();
			getScpnCatalogo().repaint();
			getScpnCatalogo().validate();
		}
		
	}
	
	private void setPaisesFiltrados() {
		String paises = "";
		for(int i = 0; i<getPnChckbxPaises().getComponentCount(); i++) {
			Component component = getPnChckbxPaises().getComponent(i);
			if (component instanceof JCheckBox) {
                JCheckBox checkBox = (JCheckBox) component;
                if (checkBox.isSelected()) {
                	paises = paises + "-" + checkBox.getActionCommand();
                }
            }
		}
		vP.getApp().setPaisesParquesFiltrados(paises);
	}
	
	private void limpiarFiltros() {
		getTxtBuscador().setText("");
		
		int maxValue = vP.getApp().getMaxPrecioAdultosParques();
		getSlPrecio().setValue(maxValue);
		getSlPrecio().repaint();
		getSlPrecio().validate();
		pintaYCambiaPrecio();
		
		getPnChckbxPaises().removeAll();
		addPaises();
		
		getPnChckbxPaises().repaint();
		getPnChckbxPaises().validate();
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
			scpnCatalogo.setViewportView(getPnParques());
		}
		return scpnCatalogo;
	}
	
	private JPanel getPnParques() {
		if (pnParques == null) {
			pnParques = new JPanel();
			pnParques.setBackground(new Color(237, 248, 255));
			pnParques.setLayout(new BoxLayout(pnParques, BoxLayout.Y_AXIS));
			
			addParques();
			getScpnCatalogo().repaint();
			getScpnCatalogo().validate();
		}
		return pnParques;
	}
	
	private void addParques() {
		getPnParques().removeAll();
		
		for (int j = 0; j < vP.getApp().getNumParquesTematicos(); j++) {
			
			final int i = j;
			
			// Panel por cada parque para añadir al ScrollPanel con BoxLayout para que la imagen y el texto se añadan en el eje X
			JPanel pnParque = new JPanel();
			pnParque.setLayout(new BoxLayout(pnParque, BoxLayout.X_AXIS));
			
			// JLabel para la imagen de cada parque
			JLabel lbImagen = new JLabel();
			setImagenAdaptada(lbImagen, vP.getApp().getParqueTematico(i).getImagen());
			pnParque.add(lbImagen);
			
			// Panel de información sobre el parque
			JPanel pnInformacion = new JPanel();
			pnInformacion.setLayout(new BorderLayout(0, 0));
			pnInformacion.setBackground(new Color(237, 248, 255));
			addInformacion(i, pnInformacion);
			pnInformacion.setBorder(BorderFactory.createCompoundBorder(new EmptyBorder(7, 7, 7, 7), pnInformacion.getBorder()));
			pnParque.add(pnInformacion);
			
			// Panel del parque alineado a la izquierda y con bordes para separar los diferentes paneles
			pnParque.setAlignmentX(JLabel.LEFT_ALIGNMENT);
			pnParque.setBorder(BorderFactory.createCompoundBorder(new EmptyBorder(7, 5, 7, 5), pnParque.getBorder()));
			pnParque.setBackground(new Color(237, 248, 255));
			
			// Cambiar tamaño del panel del parque para que tenga siempre una misma altura
	        pnParque.setMaximumSize(new Dimension(Integer.MAX_VALUE, 220));
			
			// Añadir el panel del parque al panel genérico
			getPnParques().add(pnParque);
			getPnParques().setBackground(new Color(237, 248, 255));
			
		}
		
		getPnParques().repaint();
		getPnParques().validate();
		
	}
	
	private void setImagenAdaptada(JLabel label, String rutaImagen) {
		Image imgOriginal = new ImageIcon(getClass().getResource(rutaImagen)).getImage();
		Image imgEscalada = imgOriginal.getScaledInstance(275, 205, Image.SCALE_SMOOTH);
		label.setIcon(new ImageIcon(imgEscalada));
	}
	
	private void addInformacion(int i, JPanel panel) {
		JTextArea txtInformacion = new JTextArea();
		
		String informacion = vP.getApp().getParqueTematico(i).getInformacionBasica();
		txtInformacion.setText(informacion);
		
		txtInformacion.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtInformacion.setBackground(Color.WHITE);
		txtInformacion.setForeground(new Color(60, 94, 151));
		txtInformacion.setEditable(false);
		
		DefaultCaret caret=new DefaultCaret();
        caret.setUpdatePolicy(DefaultCaret.NEVER_UPDATE); // Evitar el scroll hacia abajo
        txtInformacion.setCaret(caret);
        
        if (vP.getApp().getParqueTematico(i).isEnOferta()) {
        	String textoOferta = MessageFormat.format(textos.getString("pnCatalogoParques.lbOferta"), vP.getApp().getOferta());
        	JLabel lbOferta = new JLabel(textoOferta);
        	lbOferta.setIcon(new ImageIcon(PnCatalogoParques.class.getResource("/img/warning.png")));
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
     	btSeleccionar.setText(textos.getString("pnCatalogoParques.btSeleccionar"));
     	btSeleccionar.addActionListener(new ActionListener() {
     		public void actionPerformed(ActionEvent e) {
     			seleccionarParque(i);
     		}
     	});
     	btSeleccionar.setPreferredSize(new Dimension(100, 37));
     	panel.add(btSeleccionar, BorderLayout.SOUTH);
        
        panel.add(txtInformacion, BorderLayout.CENTER);
	}
	
	private void seleccionarParque(int i) {
		vP.getApp().setParqueTematicoEscogido(vP.getApp().getParqueTematico(i));
		vP.setResizable(false);
		vP.setBounds(100, 100, 950, 620);
		vP.setLocationRelativeTo(null);
		cardLayout.show(parent, "pnParqueT");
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
					vP.getApp().marcarReservaParqueEnProceso(false);
					vP.getApp().eliminarReservaParque();
					vP.setResizable(false);
					vP.setBounds(100, 100, 950, 620);
					vP.setLocationRelativeTo(null);
					vP.habilitarMnitParque(true);
					if(vP.getApp().hayReservaAlojamiento())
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
