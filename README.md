# Java Reminder App

A command-line Java application featuring user authentication, custom user text file persistence, and scheduled task notifications.

## Features

* **User Authentication**: Register new accounts and log in securely using local credential storage (`users.txt`).
* **User-Specific Persistence**: Automatically generates and manages separate `.txt` data files for each registered user.
* **Task Management**: Simple menu options to add, view, and complete/remove reminders.
* **Timed Scheduling**: Schedule reminders using a specific date and time (`yyyy-MM-dd HH:mm`). Background timers automatically alert you when a scheduled task expires.

## Project Structure

```text
reminder-app/
├── .gitignore
├── README.md
├── rem.java
└── user_credentials.java
```

## Prerequisites

* Java Development Kit (JDK 8 or higher)
* An IDE (like VS Code, IntelliJ IDEA, or Eclipse) or the standard Terminal/Command Prompt

## How to Run

### Option 1: Via Terminal / Command Line

1. **Clone the repository:**
   ```bash
   git clone https://github.com/your-username/reminder-app.git
   cd reminder-app
   ```

2. **Compile the source files:**
   ```bash
   javac user_credentials.java rem.java
   ```

3. **Run the program:**
   ```bash
   java user_credentials
   ```

### Option 2: Running in VS Code

1. Install the **Extension Pack for Java** in VS Code.
2. Open the project folder in VS Code (`File` > `Open Folder...`).
3. Open `user_credentials.java`.
4. Click the **Run** button above `public static void main` or press `F5`.
5. Use the built-in VS Code Terminal to interact with the app.

> **Tip:** If you encounter input issues in VS Code, ensure `java.debug.settings.console` is set to `integratedTerminal` in your VS Code settings.

## How to Use

1. **Start the App**: Launch `user_credentials`.
2. **Account Menu**: Select option `1` to register or `2` to log in.
3. **Reminder Dashboard**:
   * **1. Add a Reminder**: Type in a new task title.
   * **2. View the Reminders**: View standard and scheduled tasks.
   * **3. Task Completed**: Delete a reminder by its listed number.
   * **4. Schedule a Reminder**: Set a future timestamp (`yyyy-MM-dd HH:mm`) for a live notification.
   * **5. Exit**: Logout and return to the login menu.