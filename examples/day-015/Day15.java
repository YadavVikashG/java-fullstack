public class Day15 {
    public static void main(String[] args) { // Starts the program.
        Notification email = new EmailNotification("alex@example.com"); // Creates an email implementation.
        Notification sms = new SmsNotification("+1-555-0100"); // Creates an SMS implementation.

        sendNotification(email, "Your book is due tomorrow."); // Calls through the shared interface.
        sendNotification(sms, "Your book is due tomorrow."); // Calls the other implementation through the same interface.

        int[] values = {1, 2, 4, 5, 6}; // Creates a range with one missing number.
        System.out.println("Missing number (sum): " + findMissingBySum(values, 6)); // Uses the sum approach.
        System.out.println("Missing number (XOR): " + findMissingByXor(values, 6)); // Uses the XOR approach.
    } // Ends the main method.

    static void sendNotification(Notification notification, String message) { // Uses a shared notification contract.
        notification.send(message); // Dynamic dispatch calls the implementation selected at runtime.
    } // Ends sendNotification.

    static int findMissingBySum(int[] values, int maximum) { // Finds one missing value with sums.
        if (values == null) { // Checks for missing input.
            throw new IllegalArgumentException("Values must not be null."); // Rejects missing input.
        }
        if (maximum < 1 || values.length != maximum - 1) { // Checks the known-range assumptions.
            throw new IllegalArgumentException("Values must contain every number except one from 1 through maximum."); // Rejects invalid assumptions.
        }

        long expectedSum = (long) maximum * (maximum + 1) / 2; // Calculates the full range sum.
        long actualSum = 0; // Starts the present-value sum at zero.
        for (int value : values) { // Visits every present value.
            actualSum += value; // Adds the current value.
        }
        return (int) (expectedSum - actualSum); // Returns the one missing number.
    } // Ends findMissingBySum.

    static int findMissingByXor(int[] values, int maximum) { // Finds one missing value with XOR.
        if (values == null) { // Checks for missing input.
            throw new IllegalArgumentException("Values must not be null."); // Rejects missing input.
        }
        if (maximum < 1 || values.length != maximum - 1) { // Checks the known-range assumptions.
            throw new IllegalArgumentException("Values must contain every number except one from 1 through maximum."); // Rejects invalid assumptions.
        }

        int missing = maximum; // Starts with the maximum value.
        for (int index = 1; index < maximum; index++) { // XORs every number in the full range.
            missing ^= index; // Toggles the current full-range value.
        }
        for (int value : values) { // Visits every present value.
            missing ^= value; // Toggles each present value out.
        }
        return missing; // Returns the remaining missing number.
    } // Ends findMissingByXor.

    interface Notification { // Defines a focused behavior shared by implementations.
        void send(String message); // Declares the operation that callers can use.
    } // Ends Notification.

    static abstract class BaseNotification implements Notification { // Shares validation and output behavior.
        private final String destination; // Stores the protected delivery destination.

        BaseNotification(String destination) { // Constructs a notification base.
            if (destination == null || destination.isBlank()) { // Checks the required destination.
                throw new IllegalArgumentException("Destination must not be blank."); // Rejects a blank destination.
            }
            this.destination = destination; // Assigns the validated destination.
        } // Ends the constructor.

        @Override
        public void send(String message) { // Implements the shared notification operation.
            if (message == null || message.isBlank()) { // Checks the required message.
                throw new IllegalArgumentException("Message must not be blank."); // Rejects a blank message.
            }
            System.out.println(getChannel() + " to " + destination + ": " + message); // Uses the overridden channel name.
        } // Ends send.

        protected abstract String getChannel(); // Requires each subclass to provide its channel name.
    } // Ends BaseNotification.

    static final class EmailNotification extends BaseNotification { // Inherits shared notification behavior.
        EmailNotification(String address) { // Constructs an email notification.
            super(address); // Calls the base constructor with the email address.
        } // Ends the constructor.

        @Override
        protected String getChannel() { // Overrides the channel name.
            return "Email"; // Returns the email channel.
        } // Ends getChannel.
    } // Ends EmailNotification.

    static final class SmsNotification extends BaseNotification { // Inherits shared notification behavior.
        SmsNotification(String phoneNumber) { // Constructs an SMS notification.
            super(phoneNumber); // Calls the base constructor with the phone number.
        } // Ends the constructor.

        @Override
        protected String getChannel() { // Overrides the channel name.
            return "SMS"; // Returns the SMS channel.
        } // Ends getChannel.
    } // Ends SmsNotification.
} // Ends the Day15 class.
