package uo.cpm.modulo.ui;

import javax.help.*;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import uo.cpm.modulo.service.EIITours;

import java.awt.Toolkit;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.util.Locale;
import java.util.ResourceBundle;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JSeparator;
import javax.swing.KeyStroke;

import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.*;
import java.net.*;

public class VentanaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	private EIITours app;
	private Locale localizacion;
	private ResourceBundle textos;
	
	private JMenuBar menuBar;
	private JMenu mnReserva;
	private JMenuItem mnitAlojamiento;
	private JMenuItem mnitParque;
	private JSeparator separator1;
	private JMenuItem mnitInicio;
	private JSeparator separator2;
	private JMenuItem mnitSalir;
	private JMenu mnAyuda;
	private JMenuItem mnitContenidos;
	private JSeparator separator3;
	private JMenuItem mnitAcerca;
	
	private PnInicio pnInicio;
	
	private PnCatalogoParques pnCatalogoParques;
	private PnParqueTematico pnParqueT;
	private PnDatosParqueTematico pnDatosParqueT;
	
	private PnCatalogoAlojamientos pnCatalogoAlojamientos;
	private PnAlojamiento pnAlojamiento;
	private PnDatosAlojamiento pnDatosAlojamiento;
	
	private PnReservaExtra pnReservaExtra;
	private PnRegistro pnRegistro;
	private PnResumenReserva pnResumenReserva;
	private PnJuego pnJuego;
	private PnConfirmacionReserva pnConfirmacionReserva;
	
	public VentanaPrincipal(EIITours app) {
		
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				confirmarSalir();
			}
		});
		
		this.app = app;
		this.localizacion = Locale.getDefault(Locale.Category.FORMAT);
		this.textos = ResourceBundle.getBundle("rcs/textos", localizacion);
		
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaPrincipal.class.getResource("/img/EIITOURSLogo.png")));
		setResizable(false);
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 950, 620);
		setMinimumSize(new Dimension(950, 620));
		setLocationRelativeTo(null);
		
		contentPane = new JPanel();
		contentPane.setBackground(new Color(237, 248, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new CardLayout(0, 0));
		
		setJMenuBar(getMenuBar_1());
		
		pnInicio = new PnInicio(this, (CardLayout) contentPane.getLayout(), contentPane);
		
		pnCatalogoParques = new PnCatalogoParques(this, (CardLayout) contentPane.getLayout(), contentPane);
		pnParqueT = new PnParqueTematico(this, (CardLayout) contentPane.getLayout(), contentPane);
		pnDatosParqueT = new PnDatosParqueTematico(this, (CardLayout) contentPane.getLayout(), contentPane);
		
		pnCatalogoAlojamientos = new PnCatalogoAlojamientos(this, (CardLayout) contentPane.getLayout(), contentPane);
		pnAlojamiento = new PnAlojamiento(this, (CardLayout) contentPane.getLayout(), contentPane);
		pnDatosAlojamiento = new PnDatosAlojamiento(this, (CardLayout) contentPane.getLayout(), contentPane);
		
		pnReservaExtra = new PnReservaExtra(this, (CardLayout) contentPane.getLayout(), contentPane);
		pnRegistro = new PnRegistro(this, (CardLayout) contentPane.getLayout(), contentPane);
		pnResumenReserva = new PnResumenReserva(this, (CardLayout) contentPane.getLayout(), contentPane);
		pnJuego = new PnJuego(this, (CardLayout) contentPane.getLayout(), contentPane);
		pnConfirmacionReserva = new PnConfirmacionReserva(this, (CardLayout) contentPane.getLayout(), contentPane);
		
		contentPane.add(pnInicio, "pnInicio");
		
		contentPane.add(pnCatalogoParques, "pnCatalogoParques");
		contentPane.add(pnParqueT, "pnParqueT");
		contentPane.add(pnDatosParqueT, "pnDatosParqueT");
		
		contentPane.add(pnCatalogoAlojamientos, "pnCatalogoAlojamientos");
		contentPane.add(pnAlojamiento, "pnAlojamiento");
		contentPane.add(pnDatosAlojamiento, "pnDatosAlojamiento");
		
		contentPane.add(pnReservaExtra, "pnReservaExtra");
		contentPane.add(pnRegistro, "pnRegistro");
		contentPane.add(pnResumenReserva, "pnResumenReserva");
		contentPane.add(pnJuego, "pnJuego");
		contentPane.add(pnConfirmacionReserva, "pnConfirmacionReserva");
		
		localizar();
		
		cargarAyuda();

	}
	
	public EIITours getApp() {
		return this.app;
	}
	
	private void cargarAyuda(){
		URL hsURL;
		HelpSet hs;

		try {
			File fichero = new File("help/ayuda.hs");
			hsURL = fichero.toURI().toURL();
			hs = new HelpSet(null, hsURL);
		}
		catch (Exception e){
			System.out.println("Ayuda no encontrada");
			return;
		}
		
		HelpBroker hb = hs.createHelpBroker();
		hb.initPresentation();
		
		hb.enableHelpKey(getRootPane(),"intro", hs);
		
		hb.enableHelpOnButton(getMnitContenidos(), "intro", hs);
		
		hb.enableHelp(pnInicio, "intro", hs);
		
		hb.enableHelp(pnCatalogoParques, "parque", hs);
		hb.enableHelp(pnParqueT, "parque", hs);
		hb.enableHelp(pnDatosParqueT, "parque", hs);
		
		hb.enableHelp(pnCatalogoAlojamientos, "alojamiento", hs);
		hb.enableHelp(pnAlojamiento, "alojamiento", hs);
		hb.enableHelp(pnDatosAlojamiento, "alojamiento", hs);
		
		hb.enableHelp(pnReservaExtra, "intro", hs);
		
		hb.enableHelp(pnRegistro, "registro", hs);
		
		hb.enableHelp(pnResumenReserva, "intro", hs);
		
		hb.enableHelp(pnJuego, "juego", hs);
		
		hb.enableHelp(pnConfirmacionReserva, "intro", hs);
	}
	
	private void localizar() {
		
		setTitle(textos.getString("vP.titulo"));
		
		getMnReserva().setText(textos.getString("vP.mnReserva"));
		String mnemonicReserva = textos.getString("vP.mnReserva.mnemonic");
		getMnReserva().setMnemonic(mnemonicReserva.charAt(0));
		
		getMnitAlojamiento().setText(textos.getString("vP.mnReserva.alojamiento"));
		String mnemonicAlojamiento = textos.getString("vP.mnReserva.alojamiento.mnemonic");
		getMnitAlojamiento().setMnemonic(mnemonicAlojamiento.charAt(0));
		
		getMnitParque().setText(textos.getString("vP.mnReserva.parque"));
		String mnemonicParque = textos.getString("vP.mnReserva.parque.mnemonic");
		getMnitParque().setMnemonic(mnemonicParque.charAt(0));
		
		getMnitInicio().setText(textos.getString("vP.mnReserva.inicio"));
		String mnemonicInicio = textos.getString("vP.mnReserva.inicio.mnemonic");
		getMnitInicio().setMnemonic(mnemonicInicio.charAt(0));
		
		getMnitSalir().setText(textos.getString("vP.mnReserva.salir"));
		
		getMnAyuda().setText(textos.getString("vP.mnAyuda"));
		String mnemonicAyuda = textos.getString("vP.mnAyuda.mnemonic");
		getMnAyuda().setMnemonic(mnemonicAyuda.charAt(0));
		
		getMnitContenidos().setText(textos.getString("vP.mnAyuda.contenidos"));
		
		getMnitAcerca().setText(textos.getString("vP.mnAyuda.acercaDe"));
	}
	
	private JMenuBar getMenuBar_1() {
		if (menuBar == null) {
			menuBar = new JMenuBar();
			menuBar.add(getMnReserva());
			menuBar.add(getMnAyuda());
		}
		return menuBar;
	}
	
	private JMenu getMnReserva() {
		if (mnReserva == null) {
			mnReserva = new JMenu();
			mnReserva.add(getMnitParque());
			mnReserva.add(getMnitAlojamiento());
			mnReserva.add(getSeparator1());
			mnReserva.add(getMnitInicio());
			mnReserva.add(getSeparator2());
			mnReserva.add(getMnitSalir());
		}
		return mnReserva;
	}
	
	private JMenuItem getMnitAlojamiento() {
		if (mnitAlojamiento == null) {
			mnitAlojamiento = new JMenuItem();
			mnitAlojamiento.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					nuevaReservaAlojamiento();
				}
			});
		}
		return mnitAlojamiento;
	}
	
	private void nuevaReservaAlojamiento() {
		app.nuevaReservaAlojamiento();
		
		if (app.hayReservaParque()) {
		    String codigoParque = app.getReservaParque().getParque().getCodigoParque();
		    app.setCodigoParqueAlojamientosFiltrado(codigoParque);
		}
		else
		    app.limpiarCodigoParqueAlojamientosFiltrado();
		
		app.marcarReservaAlojamientoEnProceso(true);
		habilitarMnitAlojamiento(false);
		mostrarCatalogoAlojamientos();
	}
	
	private void mostrarCatalogoAlojamientos() {
		((CardLayout) contentPane.getLayout()).show(contentPane, "pnCatalogoAlojamientos");
	}
	
	public void habilitarMnitAlojamiento(boolean estado) {
		getMnitAlojamiento().setEnabled(estado);
	}
	
	private JMenuItem getMnitParque() {
		if (mnitParque == null) {
			mnitParque = new JMenuItem();
			mnitParque.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					nuevaReservaParque();
				}
			});
		}
		return mnitParque;
	}
	
	private void nuevaReservaParque() {
		app.nuevaReservaParque();
		
		if (app.hayReservaAlojamiento()) {
		    String codigoParque = app.getReservaAlojamiento().getAlojamiento().getCodigoParque();
		    app.setCodigoParqueParquesFiltrado(codigoParque);
		}
		else
		    app.limpiarCodigoParqueParquesFiltrado();
		
		app.marcarReservaParqueEnProceso(true);
		habilitarMnitParque(false);
		mostrarCatalogoParques();
	}
	
	private void mostrarCatalogoParques() {
		((CardLayout) contentPane.getLayout()).show(contentPane, "pnCatalogoParques");
	}
	
	public void habilitarMnitParque(boolean estado) {
		getMnitParque().setEnabled(estado);
	}
	
	private JSeparator getSeparator1() {
		if (separator1 == null) {
			separator1 = new JSeparator();
		}
		return separator1;
	}
	
	private JMenuItem getMnitInicio() {
		if (mnitInicio == null) {
			mnitInicio = new JMenuItem();
			mnitInicio.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					mostrarInicio();
				}
			});
		}
		return mnitInicio;
	}
	
	private void mostrarInicio() {
		if(JOptionPane.showConfirmDialog(this, textos.getString("vP.volverInicio")) == JOptionPane.YES_OPTION) {
			habilitarMnitAlojamiento(true);
			habilitarMnitParque(true);
			app.inicializarAplicacion();
			((CardLayout) contentPane.getLayout()).show(contentPane, "pnInicio");
		}
	}
	
	private JSeparator getSeparator2() {
		if (separator2 == null) {
			separator2 = new JSeparator();
		}
		return separator2;
	}
	
	private JMenuItem getMnitSalir() {
		if (mnitSalir == null) {
			mnitSalir = new JMenuItem();
			mnitSalir.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					confirmarSalir();
				}
			});
		}
		return mnitSalir;
	}
	
	private void confirmarSalir() {
		if(JOptionPane.showConfirmDialog(this, textos.getString("vP.salir")) == JOptionPane.YES_OPTION)
			System.exit(0);
	}
	
	private JMenu getMnAyuda() {
		if (mnAyuda == null) {
			mnAyuda = new JMenu();
			mnAyuda.add(getMnitContenidos());
			mnAyuda.add(getSeparator3());
			mnAyuda.add(getMnitAcerca());
		}
		return mnAyuda;
	}
	
	private JMenuItem getMnitContenidos() {
		if (mnitContenidos == null) {
			mnitContenidos = new JMenuItem();
			mnitContenidos.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
		}
		return mnitContenidos;
	}
	
	private JSeparator getSeparator3() {
		if (separator3 == null) {
			separator3 = new JSeparator();
		}
		return separator3;
	}
	
	private JMenuItem getMnitAcerca() {
		if (mnitAcerca == null) {
			mnitAcerca = new JMenuItem();
			mnitAcerca.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					JOptionPane.showMessageDialog(null, textos.getString("vP.mnAyuda.acercaDe.mensaje"), textos.getString("vP.mnAyuda.acercaDe.titulo"), JOptionPane.INFORMATION_MESSAGE);
				}
			});
		}
		return mnitAcerca;
	}
	
}
