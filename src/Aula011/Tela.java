package Aula011;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.SystemColor;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import java.awt.Font;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JRadioButton;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import javax.swing.SwingConstants;

public class Tela extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel Pedido;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tela frame = new Tela();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Tela() {
		setTitle("Lanchonete");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 373, 474);
		Pedido = new JPanel();
		Pedido.setBackground(SystemColor.textHighlight);
		Pedido.setForeground(SystemColor.controlText);
		Pedido.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(Pedido);
		Pedido.setLayout(null);
		
		JLabel lblTitulo = new JLabel("Faça o seu Pedido");
		lblTitulo.setHorizontalAlignment(SwingConstants.LEFT);
		lblTitulo.setForeground(SystemColor.desktop);
		lblTitulo.setFont(new Font("Viner Hand ITC", Font.PLAIN, 20));
		lblTitulo.setBounds(90, 54, 210, 33);
		Pedido.add(lblTitulo);
		
		JPanel panel = new JPanel();
		panel.setBounds(10, 129, 337, 295);
		Pedido.add(panel);
		panel.setLayout(null);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setBackground(SystemColor.text);
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Escolha sua Bebida", "", "Coca Cola", "Soda", "Suco de laranja", "Suco de limão", "Suco de melancia"}));
		comboBox.setBounds(36, 116, 137, 22);
		panel.add(comboBox);
		
		JRadioButton rdPequena = new JRadioButton("Pequena");
		rdPequena.setBounds(216, 80, 82, 23);
		panel.add(rdPequena);
		rdPequena.setBackground(SystemColor.textHighlight);
		
		JRadioButton rdMedia = new JRadioButton("Media");
		rdMedia.setBounds(156, 80, 66, 23);
		panel.add(rdMedia);
		rdMedia.setBackground(SystemColor.textHighlight);
		
		JRadioButton rdGrande = new JRadioButton("Grande");
		rdGrande.setBounds(91, 80, 82, 23);
		panel.add(rdGrande);
		rdGrande.setBackground(SystemColor.textHighlight);
		
		JLabel lblNewLabel_2 = new JLabel("Tamanho:");
		lblNewLabel_2.setBounds(36, 84, 104, 14);
		panel.add(lblNewLabel_2);
		
		JComboBox cmBoxLanhce = new JComboBox();
		cmBoxLanhce.setBounds(91, 22, 161, 22);
		panel.add(cmBoxLanhce);
		cmBoxLanhce.setModel(new DefaultComboBoxModel(new String[] {"Escolha seu lanche", "", "X-Bacon", "X-Salada", "X-Burguer"}));
		
		JLabel lblNewLabel_3 = new JLabel("Adicionais:");
		lblNewLabel_3.setBounds(6, 149, 65, 14);
		panel.add(lblNewLabel_3);
		
		JCheckBox chckBacon = new JCheckBox("Bacon");
		chckBacon.setBackground(SystemColor.textHighlight);
		chckBacon.setBounds(6, 191, 97, 23);
		panel.add(chckBacon);
		
		JCheckBox chckChedar = new JCheckBox("Chedar");
		chckChedar.setBackground(SystemColor.textHighlight);
		chckChedar.setBounds(6, 170, 97, 23);
		panel.add(chckChedar);
		
		JCheckBox chckMussarela = new JCheckBox("Mussarela");
		chckMussarela.setBackground(SystemColor.textHighlight);
		chckMussarela.setBounds(6, 210, 97, 23);
		panel.add(chckMussarela);
		
		JButton btnConfirmar = new JButton("Confirmar");
		btnConfirmar.setFont(new Font("Times New Roman", Font.BOLD, 12));
		btnConfirmar.setBackground(SystemColor.text);
		btnConfirmar.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\rating.png"));
		btnConfirmar.setBounds(190, 243, 137, 41);
		panel.add(btnConfirmar);
		
		JLabel lblNewLabel_4 = new JLabel("");
		lblNewLabel_4.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\soda.png"));
		lblNewLabel_4.setBounds(6, 105, 46, 32);
		panel.add(lblNewLabel_4);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\burger.png"));
		lblNewLabel_1.setBounds(51, 12, 46, 32);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_5 = new JLabel("");
		lblNewLabel_5.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\french-fries.png"));
		lblNewLabel_5.setBounds(6, 58, 46, 47);
		panel.add(lblNewLabel_5);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\necklace.png"));
		lblNewLabel.setBounds(0, -13, 38, 44);
		Pedido.add(lblNewLabel);
		
		JLabel lblNewLabel_6 = new JLabel("");
		lblNewLabel_6.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\necklace.png"));
		lblNewLabel_6.setBounds(26, -13, 38, 44);
		Pedido.add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("");
		lblNewLabel_7.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\necklace.png"));
		lblNewLabel_7.setBounds(55, -13, 38, 44);
		Pedido.add(lblNewLabel_7);
		
		JLabel lblNewLabel_8 = new JLabel("");
		lblNewLabel_8.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\necklace.png"));
		lblNewLabel_8.setBounds(74, -13, 38, 44);
		Pedido.add(lblNewLabel_8);
		
		JLabel lblNewLabel_9 = new JLabel("");
		lblNewLabel_9.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\necklace.png"));
		lblNewLabel_9.setBounds(103, -13, 38, 44);
		Pedido.add(lblNewLabel_9);
		
		JLabel lblNewLabel_10 = new JLabel("");
		lblNewLabel_10.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\necklace.png"));
		lblNewLabel_10.setBounds(131, -13, 38, 44);
		Pedido.add(lblNewLabel_10);
		
		JLabel lblNewLabel_11 = new JLabel("");
		lblNewLabel_11.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\necklace.png"));
		lblNewLabel_11.setBounds(158, -13, 38, 44);
		Pedido.add(lblNewLabel_11);
		
		JLabel lblNewLabel_12 = new JLabel("");
		lblNewLabel_12.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\necklace.png"));
		lblNewLabel_12.setBounds(179, -13, 38, 44);
		Pedido.add(lblNewLabel_12);
		
		JLabel lblNewLabel_13 = new JLabel("");
		lblNewLabel_13.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\necklace.png"));
		lblNewLabel_13.setBounds(206, -13, 38, 44);
		Pedido.add(lblNewLabel_13);
		
		JLabel lblNewLabel_14 = new JLabel("");
		lblNewLabel_14.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\necklace.png"));
		lblNewLabel_14.setBounds(231, -13, 38, 44);
		Pedido.add(lblNewLabel_14);
		
		JLabel lblNewLabel_15 = new JLabel("");
		lblNewLabel_15.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\necklace.png"));
		lblNewLabel_15.setBounds(254, -13, 38, 44);
		Pedido.add(lblNewLabel_15);
		
		JLabel lblNewLabel_16 = new JLabel("");
		lblNewLabel_16.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\necklace.png"));
		lblNewLabel_16.setBounds(279, -13, 38, 44);
		Pedido.add(lblNewLabel_16);
		
		JLabel lblNewLabel_17 = new JLabel("");
		lblNewLabel_17.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\necklace.png"));
		lblNewLabel_17.setBounds(302, -13, 38, 44);
		Pedido.add(lblNewLabel_17);
		
		JLabel lblNewLabel_18 = new JLabel("");
		lblNewLabel_18.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\necklace.png"));
		lblNewLabel_18.setBounds(327, -13, 38, 44);
		Pedido.add(lblNewLabel_18);
		
		JLabel lblNewLabel_19 = new JLabel("");
		lblNewLabel_19.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\digital.png"));
		lblNewLabel_19.setBounds(66, 54, 46, 33);
		Pedido.add(lblNewLabel_19);

	}
}
