package medicinereminder;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

class LoginFrame extends JFrame {
	private final LoginService loginService = new LoginService();
	private final ReminderManager reminderManager;

	LoginFrame(ReminderManager reminderManager) {
		super("Medicine Reminder - Login");
		this.reminderManager = reminderManager;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(380, 220);
		setLocationRelativeTo(null);
		buildUI();
	}

	private void buildUI() {
		JPanel panel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 8, 8, 8);
		gbc.anchor = GridBagConstraints.WEST;

		JLabel userLabel = new JLabel("Username:");
		JTextField userField = new JTextField(18);
		JLabel passLabel = new JLabel("Password:");
		JPasswordField passField = new JPasswordField(18);
		JButton loginBtn = new JButton("Login");

		gbc.gridx = 0; gbc.gridy = 0; panel.add(userLabel, gbc);
		gbc.gridx = 1; gbc.gridy = 0; panel.add(userField, gbc);
		gbc.gridx = 0; gbc.gridy = 1; panel.add(passLabel, gbc);
		gbc.gridx = 1; gbc.gridy = 1; panel.add(passField, gbc);
		gbc.gridx = 1; gbc.gridy = 2; panel.add(loginBtn, gbc);

		loginBtn.addActionListener(_ -> {
			try {
				String user = userField.getText() == null ? "" : userField.getText().trim();
				char[] pwd = passField.getPassword();
				String pass = pwd == null ? "" : new String(pwd);
				if (loginService.authenticate(user, pass)) {
					openMainFrame();
				} else {
					JOptionPane.showMessageDialog(this, "Invalid credentials", "Error", JOptionPane.ERROR_MESSAGE);
				}
			} catch (RuntimeException | Error ex) {
				JOptionPane.showMessageDialog(this, String.valueOf(ex), "Login Error", JOptionPane.ERROR_MESSAGE);
			}
		});

		getContentPane().setLayout(new BorderLayout());
		getContentPane().add(panel, BorderLayout.CENTER);
	}

	private void openMainFrame() {
		MainFrame main = new MainFrame(reminderManager);
		main.setVisible(true);
		main.setAlwaysOnTop(true);
		main.toFront();
		main.requestFocus();
		main.setAlwaysOnTop(false);
		dispose();
	}
}


