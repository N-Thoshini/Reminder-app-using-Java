import java.util.*;
import java.io.*;
import java.text.SimpleDateFormat;

public class rem {

    static ArrayList<String> reminders = new ArrayList<>();
    static Map<String, Date> scheduledReminders = new HashMap<>();
    static String fileName;

    public static void setFileName(String newFileName) {
        fileName = newFileName;
    }

    public static void removeReminders(Scanner sc) {
        System.out.println("Your reminders are:");
        int number = 1;
        for (String reminder : reminders) {
            System.out.println(number + ". " + reminder);
            number++;
        }
        System.out.println("Enter the number of the reminder you want to remove:");
        int index = sc.nextInt();
        sc.nextLine();

        if (index > 0 && index <= reminders.size()) {
            System.out.println("Removing reminder: " + reminders.get(index - 1));
            reminders.remove(index - 1);
            saveReminders();
        } else {
            System.out.println("Invalid reminder number.");
        }
    }

    public static void loadReminders() {
        reminders.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                reminders.add(line);
            }
        } catch (IOException e) {
            System.out.println("No previous reminders found.");
        }
    }

    public static void saveReminders() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (String reminder : reminders) {
                writer.write(reminder);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving reminders.");
        }
    }

    public static void addReminder(Scanner sc) {
        System.out.println("Enter the title of reminder:");
        String a = sc.nextLine();
        reminders.add(a);
        saveReminders();
        System.out.println("You have added your reminder: " + a);
        System.out.println();
    }

    public static void scheduleReminder(Scanner sc) {
        try {
            System.out.println("Enter the title of the reminder:");
            String title = sc.nextLine();

            System.out.println("Enter the date and time for the reminder (format: yyyy-MM-dd HH:mm):");
            String dateTimeStr = sc.nextLine();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date date = sdf.parse(dateTimeStr);

            if (date.before(new Date())) {
                System.out.println("The time you entered is in the past. Please enter a future time.");
                return;
            }

            scheduledReminders.put(title, date);
            System.out.println("Reminder scheduled: " + title + " at " + sdf.format(date));

            // Schedule the reminder
            Timer timer = new Timer();
            timer.schedule(new TimerTask() {
                @Override
                public void run() {
                    System.out.println("Reminder: " + title + " - Time's up!");
                }
            }, date);
        } catch (Exception e) {
            System.out.println("Error scheduling reminder. Please ensure the date format is correct.");
        }
    }

    public static void viewReminders() {
        if (reminders.isEmpty()) {
            System.out.println("NO REMINDERS ARE SET");
        } else {
            System.out.println("Your reminders are:");
            for (String reminder : reminders) {
                System.out.println(" - " + reminder);
                System.out.println();
            }
        }

        if (!scheduledReminders.isEmpty()) {
            System.out.println("Your scheduled reminders are:");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            for (Map.Entry<String, Date> entry : scheduledReminders.entrySet()) {
                System.out.println(" - " + entry.getKey() + " at " + sdf.format(entry.getValue()));
            }
        }
    }

    public static void main(String username) {
        Scanner sc = new Scanner(System.in);
        setFileName(username + ".txt");
        loadReminders();

        System.out.println("WELCOME TO REMINDER APP:");
        boolean run = true;
        while (run) {
            System.out.println("SELECT AN OPTION:");
            System.out.println("1. ADD A REMINDER");
            System.out.println("2. VIEW THE REMINDERS");
            System.out.println("3. TASK COMPLETED....REMOVE REMINDER");
            System.out.println("4. SCHEDULE A REMINDER");
            System.out.println("5. EXIT");
            System.out.println("Enter your choice:");
            int entered_value = sc.nextInt();
            sc.nextLine();

            switch (entered_value) {
                case 1:
                    addReminder(sc);
                    break;
                case 2:
                    viewReminders();
                    break;
                case 3:
                    removeReminders(sc);
                    break;
                case 4:
                    scheduleReminder(sc);
                    break;
                case 5:
                    run = false;
                    System.out.println("Exited.");
                    user_credentials.main(null);
                    break;
                default:
                    System.out.println("Invalid choice. Please select again.");
            }
        }
        sc.close();
    }
}
 