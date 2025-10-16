package medicinereminder;

import javax.swing.SwingUtilities;

public class MainSwing {
	public static void main(String[] args) {
		Thread.setDefaultUncaughtExceptionHandler((_, e) -> {
            javax.swing.SwingUtilities.invokeLater(() -> {
                javax.swing.JOptionPane.showMessageDialog(null, String.valueOf(e), "Unexpected Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            });
        });
        SwingUtilities.invokeLater(() -> {
			ReminderManager reminderManager = new ReminderManager();
			LoginFrame login = new LoginFrame(reminderManager);
			login.setVisible(true);
		});
	}
}


