import java.util.*;

/* Message Class */
class Message {
    String user;
    String text;
    String priority;
    String time;

    Message(String user, String text, String priority, String time) {
        this.user = user;
        this.text = text;
        this.priority = priority;
        this.time = time;
    }
}

/* File Class */
class FileItem {
    String name;
    String size;

    FileItem(String name, String size) {
        this.name = name;
        this.size = size;
    }
}

/* Whiteboard Class */
class Whiteboard {

    Stack<String> undoStack = new Stack<>();
    Stack<String> redoStack = new Stack<>();

    void draw(String action) {
        undoStack.push(action);
        redoStack.clear();
        System.out.println("Drawing action added.");
    }

    void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }

        redoStack.push(undoStack.pop());
        System.out.println("Undo successful.");
    }

    void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("Nothing to redo.");
            return;
        }

        undoStack.push(redoStack.pop());
        System.out.println("Redo successful.");
    }

    void clearBoard() {
        undoStack.clear();
        redoStack.clear();
        System.out.println("Whiteboard cleared.");
    }
}

/* Main System */
public class StudyForgeSystem {

    static Scanner sc = new Scanner(System.in);

    static List<Message> messages = new ArrayList<>();
    static List<FileItem> files = new ArrayList<>();

    static Whiteboard board = new Whiteboard();

    static boolean cameraOn = false;

    public static void main(String[] args) {

        System.out.println("===== STUDYFORGE GROUP SYSTEM =====");

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Group Name: ");
        String group = sc.nextLine();

        System.out.println("\nWelcome " + username + " to group: " + group);

        while (true) {

            System.out.println("\n----- MAIN MENU -----");
            System.out.println("1. Send Message");
            System.out.println("2. View Messages");
            System.out.println("3. Search Messages");
            System.out.println("4. Sort Messages");
            System.out.println("5. Share File");
            System.out.println("6. View Files");
            System.out.println("7. Whiteboard");
            System.out.println("8. Start Camera");
            System.out.println("9. Stop Camera");
            System.out.println("10. Clear All Data");
            System.out.println("0. Exit");

            System.out.print("Choose Option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    sendMessage(username);
                    break;

                case 2:
                    displayMessages();
                    break;

                case 3:
                    searchMessages();
                    break;

                case 4:
                    sortMessages();
                    break;

                case 5:
                    shareFile();
                    break;

                case 6:
                    showFiles();
                    break;

                case 7:
                    whiteboardMenu();
                    break;

                case 8:
                    startCamera();
                    break;

                case 9:
                    stopCamera();
                    break;

                case 10:
                    clearAll();
                    break;

                case 0:
                    System.out.println("Exiting StudyForge...");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    /* Send Message */
    static void sendMessage(String user) {

        System.out.print("Enter message: ");
        String text = sc.nextLine();

        System.out.print("Priority (normal/high): ");
        String priority = sc.nextLine();

        String time = new Date().toString();

        messages.add(new Message(user, text, priority, time));

        System.out.println("Message Sent.");
    }

    /* Display Messages */
    static void displayMessages() {

        if (messages.isEmpty()) {
            System.out.println("No messages yet.");
            return;
        }

        for (Message m : messages) {
            System.out.println(m.user + " [" + m.priority + "] : " + m.text + " (" + m.time + ")");
        }

        System.out.println("Total Messages: " + messages.size());
    }

    /* Search Messages */
    static void searchMessages() {

        System.out.print("Enter keyword: ");
        String key = sc.nextLine().toLowerCase();

        boolean found = false;

        for (Message m : messages) {

            if (m.text.toLowerCase().contains(key) ||
                m.user.toLowerCase().contains(key)) {

                System.out.println(m.user + ": " + m.text);
                found = true;
            }
        }

        if (!found)
            System.out.println("No matching messages.");
    }

    /* Sort Messages */
    static void sortMessages() {

        Collections.sort(messages, (a, b) -> {

            if (a.priority.equalsIgnoreCase("high") &&
                !b.priority.equalsIgnoreCase("high"))
                return -1;

            if (!a.priority.equalsIgnoreCase("high") &&
                b.priority.equalsIgnoreCase("high"))
                return 1;

            return a.text.compareToIgnoreCase(b.text);
        });

        System.out.println("Messages sorted by priority.");
    }

    /* Share File */
    static void shareFile() {

        System.out.print("Enter File Name: ");
        String name = sc.nextLine();

        System.out.print("Enter File Size: ");
        String size = sc.nextLine();

        files.add(new FileItem(name, size));

        System.out.println("File Shared Successfully.");
    }

    /* Show Files */
    static void showFiles() {

        if (files.isEmpty()) {
            System.out.println("No files shared.");
            return;
        }

        for (FileItem f : files) {
            System.out.println(f.name + " (" + f.size + ")");
        }
    }

    /* Whiteboard Menu */
    static void whiteboardMenu() {

        while (true) {

            System.out.println("\n--- WHITEBOARD ---");
            System.out.println("1. Draw");
            System.out.println("2. Undo");
            System.out.println("3. Redo");
            System.out.println("4. Clear");
            System.out.println("0. Back");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter drawing action: ");
                    board.draw(sc.nextLine());
                    break;

                case 2:
                    board.undo();
                    break;

                case 3:
                    board.redo();
                    break;

                case 4:
                    board.clearBoard();
                    break;

                case 0:
                    return;
            }
        }
    }

    /* Start Camera */
    static void startCamera() {

        if (cameraOn) {
            System.out.println("Camera already running.");
        } else {
            cameraOn = true;
            System.out.println("Camera Started (simulation).");
        }
    }

    /* Stop Camera */
    static void stopCamera() {

        if (!cameraOn) {
            System.out.println("Camera already stopped.");
        } else {
            cameraOn = false;
            System.out.println("Camera Stopped.");
        }
    }

    /* Clear All Data */
    static void clearAll() {

        messages.clear();
        files.clear();
        board.clearBoard();

        System.out.println("All group data cleared.");
    }
}