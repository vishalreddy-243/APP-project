package medicinereminder;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

class ReminderManager {
    private final List<ScheduledReminder> reminders = new ArrayList<>();
    private final List<ReminderListener> listeners = new ArrayList<>();
    private final Timer timer = new Timer("medicine-reminders", true);

	public boolean scheduleReminder(Reminder reminder) {
		LocalDateTime now = LocalDateTime.now();
		if (reminder.getScheduledAt().isBefore(now)) {
			return false;
		}

        TimerTask task = new TimerTask() {
			@Override
			public void run() {
				System.out.println("\n[REMINDER] Take medicine: " + reminder.getMedicineName() + (reminder.getNotes().isEmpty() ? "" : " (" + reminder.getNotes() + ")"));
                notifyListeners(reminder);
			}
		};

		long delayMillis = Duration.between(now, reminder.getScheduledAt()).toMillis();
		if (reminder.getType() == Reminder.Type.ONE_TIME) {
			timer.schedule(task, delayMillis);
			reminders.add(new ScheduledReminder(reminder, task));
		} else {
			long periodMillis = Duration.ofHours(reminder.getIntervalHours()).toMillis();
			timer.scheduleAtFixedRate(task, delayMillis, periodMillis);
			reminders.add(new ScheduledReminder(reminder, task));
		}
		System.out.println("Reminder ID: " + reminder.getId());
		return true;
	}

    public void addListener(ReminderListener listener) {
        listeners.add(listener);
    }

    public void removeListener(ReminderListener listener) {
        listeners.remove(listener);
    }

    private void notifyListeners(Reminder reminder) {
        for (ReminderListener listener : listeners) {
            try {
                listener.onReminderDue(reminder);
            } catch (Exception ignored) {
            }
        }
    }

	public void listReminders() {
		if (reminders.isEmpty()) {
			System.out.println("No reminders scheduled.\n");
			return;
		}
		System.out.println("-- Reminders --");
		for (ScheduledReminder sr : reminders) {
			System.out.println(sr.reminder.describe());
		}
		System.out.println();
	}

	public boolean cancelReminder(String id) {
		for (int i = 0; i < reminders.size(); i++) {
			ScheduledReminder sr = reminders.get(i);
			if (sr.reminder.getId().startsWith(id) || sr.reminder.getId().equals(id)) {
				sr.task.cancel();
				reminders.remove(i);
				return true;
			}
		}
		return false;
	}

	public void shutdown() {
		for (ScheduledReminder sr : reminders) {
			sr.task.cancel();
		}
		timer.cancel();
		reminders.clear();
	}

	private static class ScheduledReminder {
		final Reminder reminder;
		final TimerTask task;
		ScheduledReminder(Reminder reminder, TimerTask task) {
			this.reminder = reminder;
			this.task = task;
		}
	}
}


