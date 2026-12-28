

/*
Name: Bernice Ganyo
Student ID: 22444849
Question 4: Abstraction
*/

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null
                && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int length = getMessage().length();
        int parts = (length + 159) / 160;
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
            return "Cannot schedule SMS: invalid recipient.";
        }

        return "SMS to " + getRecipient()
                + " scheduled for " + dateTime;
    }
}
