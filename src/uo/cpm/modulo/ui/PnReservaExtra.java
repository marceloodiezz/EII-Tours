package uo.cpm.modulo.ui;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.text.DefaultCaret;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class PnReservaExtra extends JPanel {

	private static final long serialVersionUID = 1L;

	private VentanaPrincipal vP;
	private Locale localizacion;
	private ResourceBundle textos;
	
	private CardLayout cardLayout;
	private JPanel parent;
	
	private JScrollPane scpnReserva;
	private JButton btAddParqueTematico;
	private JButton btAddAlojamiento;
	private JButton btVolver;
	private JButton btFinalizar;
	
	public PnReservaExtra(VentanaPrincipal vP, CardLayout cardLayout, JPanel parent) {
		addComponentListener(new ComponentAdapter() {
			@Override
			public void componentShown(ComponentEvent e) {
				localizar();
				
				comprobarReservas();
				
				addInformacionReserva();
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
		
		add(getScpnReserva());
		add(getBtAddParqueTematico());
		add(getBtAddAlojamiento());
		add(getBtVolver());
		add(getBtFinalizar());

	}
	
	private void localizar() {
		
		getBtAddParqueTematico().setText(textos.getString("pnReservaExtra.btAddParqueTematico"));
		String mnemonicParque = textos.getString("pnReservaExtra.btAddParqueTematico.mnemonic");
		getBtAddParqueTematico().setMnemonic(mnemonicParque.charAt(0));
		
		getBtAddAlojamiento().setText(textos.getString("pnReservaExtra.btAddAlojamiento"));
		String mnemonicAlojamiento = textos.getString("pnReservaExtra.btAddAlojamiento.mnemonic");
		getBtAddAlojamiento().setMnemonic(mnemonicAlojamiento.charAt(0));
		
		getBtVolver().setText(textos.getString("pnReservaExtra.btVolver"));
		String mnemonicVolver = textos.getString("pnReservaExtra.btVolver.mnemonic");
		getBtVolver().setMnemonic(mnemonicVolver.charAt(0));
		
		getBtFinalizar().setText(textos.getString("pnReservaExtra.btFinalizar"));
		String mnemonicFinalizar = textos.getString("pnReservaExtra.btFinalizar.mnemonic");
		getBtFinalizar().setMnemonic(mnemonicFinalizar.charAt(0));
		
	}
	
	private void comprobarReservas() {
		if(vP.getApp().hayReservaAlojamiento())
			getBtAddAlojamiento().setEnabled(false);
		else
			getBtAddAlojamiento().setEnabled(true);
		
		if(vP.getApp().hayReservaParque())
			getBtAddParqueTematico().setEnabled(false);
		else
			getBtAddParqueTematico().setEnabled(true);
	}
	
	private JScrollPane getScpnReserva() {
		if (scpnReserva == null) {
			scpnReserva = new JScrollPane();
			scpnReserva.setBounds(175, 42, 600, 290);
		}
		return scpnReserva;
	}
	
	private void addInformacionReserva() {
		JTextArea txtaInformacion = new JTextArea();
		
		String informacion = vP.getApp().getReserva().getInformacionActual();
		txtaInformacion.setText(informacion);
		
		txtaInformacion.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtaInformacion.setForeground(new Color(60, 94, 151));
		
		txtaInformacion.setWrapStyleWord(true);
		txtaInformacion.setLineWrap(true);
		txtaInformacion.setEditable(false);
		
		DefaultCaret caret=new DefaultCaret();
        caret.setUpdatePolicy(DefaultCaret.NEVER_UPDATE); // Evitar el scroll hacia abajo
        txtaInformacion.setCaret(caret);
        
        getScpnReserva().setViewportView(txtaInformacion);
	}
	
	private JButton getBtAddParqueTematico() {
		if (btAddParqueTematico == null) {
			btAddParqueTematico = new JButton();
			btAddParqueTematico.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					nuevaReservaParque();
				}
			});
			btAddParqueTematico.setBackground(Color.WHITE);
			btAddParqueTematico.setForeground(new Color(60, 94, 151));
			btAddParqueTematico.setFont(new Font("Tahoma", Font.BOLD, 15));
			btAddParqueTematico.setBounds(337, 374, 276, 55);
		}
		return btAddParqueTematico;
	}
	
	private void nuevaReservaParque() {
		vP.getApp().nuevaReservaParque();
		
		if (vP.getApp().hayReservaAlojamiento()) {
		    String codigoParque = vP.getApp().getReservaAlojamiento().getAlojamiento().getCodigoParque();
		    vP.getApp().setCodigoParqueParquesFiltrado(codigoParque);
		}
		else
		    vP.getApp().limpiarCodigoParqueParquesFiltrado();
		
		vP.getApp().marcarReservaParqueEnProceso(true);
		vP.habilitarMnitParque(false);
		mostrarCatalogoParques();
	}
	
	private void mostrarCatalogoParques() {
		cardLayout.show(parent, "pnCatalogoParques");
	}
	
	private JButton getBtAddAlojamiento() {
		if (btAddAlojamiento == null) {
			btAddAlojamiento = new JButton();
			btAddAlojamiento.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					nuevaReservaAlojamiento();
				}
			});
			btAddAlojamiento.setBackground(Color.WHITE);
			btAddAlojamiento.setForeground(new Color(60, 94, 151));
			btAddAlojamiento.setFont(new Font("Tahoma", Font.BOLD, 15));
			btAddAlojamiento.setBounds(337, 434, 276, 55);
		}
		return btAddAlojamiento;
	}
	
	private void nuevaReservaAlojamiento() {
		vP.getApp().nuevaReservaAlojamiento();
		
		if (vP.getApp().hayReservaParque()) {
		    String codigoParque = vP.getApp().getReservaParque().getParque().getCodigoParque();
		    vP.getApp().setCodigoParqueAlojamientosFiltrado(codigoParque);
		}
		else
		    vP.getApp().limpiarCodigoParqueAlojamientosFiltrado();
		
		vP.getApp().marcarReservaAlojamientoEnProceso(true);
		vP.habilitarMnitAlojamiento(false);
		mostrarCatalogoAlojamientos();
	}
	
	private void mostrarCatalogoAlojamientos() {
		cardLayout.show(parent, "pnCatalogoAlojamientos");
	}

	
	private JButton getBtVolver() {
		if (btVolver == null) {
			btVolver = new JButton();
			btVolver.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					if(vP.getApp().hayReservaParque() && vP.getApp().hayReservaAlojamiento()) {
						if(vP.getApp().isUltimaReservaParque()) {
							vP.getApp().marcarReservaParqueEnProceso(true);
							vP.getApp().marcarReservaParqueFinalizada(false);
							cardLayout.show(parent, "pnDatosParqueT");
						}
						else {
							vP.getApp().marcarReservaAlojamientoEnProceso(true);
							vP.getApp().marcarReservaAlojamientoFinalizada(false);
							cardLayout.show(parent, "pnDatosAlojamiento");
						}
						return;
					}
					
					if(vP.getApp().hayReservaParque()) {
						vP.getApp().marcarReservaParqueEnProceso(true);
						vP.getApp().marcarReservaParqueFinalizada(false);
						cardLayout.show(parent, "pnDatosParqueT");
					}
					else if(vP.getApp().hayReservaAlojamiento()) {
						vP.getApp().marcarReservaAlojamientoEnProceso(true);
						vP.getApp().marcarReservaAlojamientoFinalizada(false);
						cardLayout.show(parent, "pnDatosAlojamiento");
					}
					else
						cardLayout.show(parent, "pnInicio");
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
					cardLayout.show(parent, "pnRegistro");
				}
			});
			btFinalizar.setBackground(Color.WHITE);
			btFinalizar.setForeground(new Color(60, 94, 151));
			btFinalizar.setFont(new Font("Tahoma", Font.BOLD, 14));
			btFinalizar.setBounds(745, 500, 170, 37);
		}
		return btFinalizar;
	}

}
