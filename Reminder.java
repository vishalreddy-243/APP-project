package medicinereminder;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

class Reminder {
	public enum Type { ONE_TIME, RECURRING_HOURLY }

	private final String id;
	private final String medicineName;
	private final String notes;
	private final Type type;
	private final LocalDateTime scheduledAt;
	private final Integer intervalHours; // only for recurring

    private Reminder(String id, String medicineName, String notes, Type type, LocalDateTime scheduledAt, Integer intervalHours) {
		this.id = id;
		this.medicineName = medicineName;
        this.notes = notes == null ? "" : notes;
		this.type = type;
		this.scheduledAt = scheduledAt;
		this.intervalHours = intervalHours;
	}

	public static Reminder oneTime(String name, String notes, LocalDateTime dateTime) {
		return new Reminder(UUID.randomUUID().toString(), name, notes, Type.ONE_TIME, dateTime, null);
	}

	public static Reminder recurringEveryHours(String name, String notes, LocalDateTime firstTime, int hours) {
		return new Reminder(UUID.randomUUID().toString(), name, notes, Type.RECURRING_HOURLY, firstTime, hours);
	}

	public String getId() { return id; }
	public String getMedicineName() { return medicineName; }
    public String getNotes() { return notes == null ? "" : notes; }
	public Type getType() { return type; }
	public LocalDateTime getScheduledAt() { return scheduledAt; }
	public Integer getIntervalHours() { return intervalHours; }

	public String describe() {
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String safeNotes = getNotes();
        String base = "[#" + id.substring(0, 8) + "] " + medicineName + " - ";
        if (type == Type.ONE_TIME) {
            return base + "one-time at " + scheduledAt.format(fmt) + (safeNotes.isEmpty() ? "" : " (" + safeNotes + ")");
        } else {
            return base + "every " + intervalHours + "h, next at " + scheduledAt.format(fmt) + (safeNotes.isEmpty() ? "" : " (" + safeNotes + ")");
        }
	}
}


