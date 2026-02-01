package uo.cpm.modulo.ui;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class PnInicio extends JPanel {

	private static final long serialVersionUID = 1L;
	
	private VentanaPrincipal vP;
	private Locale localizacion;
	private ResourceBundle textos;
	
	private CardLayout cardLayout;
	private JPanel parent;
	
	private JLabel lbLogo;
	private JLabel lbTitulo;
	private JButton btReservaParque;
	private JButton btReservaAlojamiento;
	private JLabel lbInformacionOferta;

	public PnInicio(VentanaPrincipal vP, CardLayout cardLayout, JPanel parent) {
		addComponentListener(new ComponentAdapter() {
			@Override
			public void componentShown(ComponentEvent e) {
				actualizarInformacionOferta();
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
		
		add(getLbLogo());
		add(getLbTitulo());
		add(getBtReservaParque());
		add(getBtReservaAlojamiento());
		add(getLbInformacionOferta());
		

		localizar();

	}
	
	private void localizar() {
		
		getLbTitulo().setText(textos.getString("pnPrincipal.lbTitulo"));
		
		getBtReservaParque().setText(textos.getString("pnPrincipal.btReservaParque"));
		String mnemonicRP = textos.getString("pnPrincipal.btReservaParque.mnemonic");
		getBtReservaParque().setMnemonic(mnemonicRP.charAt(0));
		
		getBtReservaAlojamiento().setText(textos.getString("pnPrincipal.btReservaAlojamiento"));
		String mnemonicRA = textos.getString("pnPrincipal.btReservaAlojamiento.mnemonic");
		getBtReservaAlojamiento().setMnemonic(mnemonicRA.charAt(0));
		
		String textoOferta = MessageFormat.format(
									textos.getString("pnPrincipal.lbOferta"),
									vP.getApp().getParqueEnOferta().getDenominacion(),
									vP.getApp().getOferta());
		getLbInformacionOferta().setText(textoOferta);
	}
	
	private JLabel getLbLogo() {
		if (lbLogo == null) {
			lbLogo = new JLabel("");
			lbLogo.setIcon(new ImageIcon(VentanaPrincipal.class.getResource("/img/EIITOURSLogo.png")));
			lbLogo.setBounds(133, 64, 200, 218);
		}
		return lbLogo;
	}
	
	private JLabel getLbTitulo() {
		if (lbTitulo == null) {
			lbTitulo = new JLabel();
			lbTitulo.setForeground(new Color(60, 94, 151));
			lbTitulo.setFont(new Font("Tahoma", Font.BOLD, 80));
			lbTitulo.setBounds(357, 107, 460, 130);
		}
		return lbTitulo;
	}
	
	private JLabel getLbInformacionOferta() {
		if (lbInformacionOferta == null) {
			lbInformacionOferta = new JLabel();
			lbInformacionOferta.setIcon(new ImageIcon(VentanaPrincipal.class.getResource("/img/warning.png")));
			lbInformacionOferta.setForeground(new Color(240, 173, 51));
			lbInformacionOferta.setFont(new Font("Tahoma", Font.BOLD, 15));
			lbInformacionOferta.setHorizontalAlignment(SwingConstants.CENTER);
			lbInformacionOferta.setBounds(110, 311, 730, 60);
		}
		return lbInformacionOferta;
	}
	
	private void actualizarInformacionOferta() {
		String textoOferta = MessageFormat.format(
									textos.getString("pnPrincipal.lbOferta"),
									vP.getApp().getParqueEnOferta().getDenominacion(),
									vP.getApp().getOferta());
		getLbInformacionOferta().setText(textoOferta);
	}
	
	private JButton getBtReservaParque() {
		if (btReservaParque == null) {
			btReservaParque = new JButton();
			btReservaParque.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					nuevaReservaParque();
				}
			});
			btReservaParque.setBackground(Color.WHITE);
			btReservaParque.setForeground(new Color(60, 94, 151));
			btReservaParque.setFont(new Font("Tahoma", Font.BOLD, 16));
			btReservaParque.setBounds(330, 381, 290, 60);
		}
		return btReservaParque;
	}
	
	private void nuevaReservaParque() {
		vP.getApp().nuevaReservaParque();
		vP.getApp().limpiarFiltrosCodigoParque();
		vP.getApp().marcarReservaParqueEnProceso(true);
		vP.habilitarMnitParque(false);
		mostrarCatalogoParques();
	}
	
	private void mostrarCatalogoParques() {
		cardLayout.show(parent, "pnCatalogoParques");
	}
	
	private JButton getBtReservaAlojamiento() {
		if (btReservaAlojamiento == null) {
			btReservaAlojamiento = new JButton();
			btReservaAlojamiento.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					nuevaReservaAlojamiento();
				}
			});
			btReservaAlojamiento.setBackground(Color.WHITE);
			btReservaAlojamiento.setForeground(new Color(60, 94, 151));
			btReservaAlojamiento.setFont(new Font("Tahoma", Font.BOLD, 16));
			btReservaAlojamiento.setBounds(330, 461, 290, 60);
		}
		return btReservaAlojamiento;
	}
	
	private void nuevaReservaAlojamiento() {
		vP.getApp().nuevaReservaAlojamiento();
		vP.getApp().limpiarFiltrosCodigoParque();
		vP.getApp().marcarReservaAlojamientoEnProceso(true);
		vP.habilitarMnitAlojamiento(false);
		mostrarCatalogoAlojamientos();
	}
	
	private void mostrarCatalogoAlojamientos() {
		cardLayout.show(parent, "pnCatalogoAlojamientos");
	}

}
