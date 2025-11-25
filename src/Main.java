import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static ArrayList<String> myArrList = new ArrayList<>();
    private static Scanner in = new Scanner(System.in);

    private static boolean needsToBeSaved = false;
    private static String currentFilename = null;

    public static void main(String[] args) {
        boolean done = false;
        String cmd;


        do {
            displayList();
            displayMenu();


            cmd = SafeInput.getRegExString(in, "Enter command [A, D, I, M, C, O, S. V, Q]: ", "[AaDdIiMmCcOoSsVvQq]");

            if (cmd.equalsIgnoreCase("A")) {
                addItem();
            } else if (cmd.equalsIgnoreCase("D")) {
                deleteItem();
            } else if (cmd.equalsIgnoreCase("I")) {
                insertItem();
            } else if (cmd.equalsIgnoreCase("M")) {
                moveItem();
            } else if (cmd.equalsIgnoreCase("C")) {
                clearList();
            } else if (cmd.equalsIgnoreCase("O")) {
                openList();
            } else if (cmd.equalsIgnoreCase("S")) {
                saveList();
            } else if (cmd.equalsIgnoreCase("V")) {
                printList();
            } else if (cmd.equalsIgnoreCase("Q")) {
                done = quitProgram();
            }

        } while (!done);

        System.out.println("Goodbye!");
    }



    private static void addItem() {
        String item = SafeInput.getNonZeroLenString(in, "Enter item to add: ");
        myArrList.add(item);
        needsToBeSaved = true;
        System.out.println("Added: " + item);
    }

    private static void deleteItem() {
        if (myArrList.isEmpty()) {
            System.out.println("List is empty — nothing to delete.");
            return;
        }

        printListNumbered();
        int choice = SafeInput.getRangedInt(in, "Enter item number to delete: ", 1, myArrList.size());
        String removed = myArrList.remove(choice - 1);
        System.out.println("Deleted: " + removed);
    }

    private static void insertItem() {
        if (myArrList.isEmpty()) {
            System.out.println("List is empty — inserting at position 1.");
        } else {
            printListNumbered();
        }

        int pos = SafeInput.getRangedInt(in, "Enter position to insert (1 to " + (myArrList.size() + 1) + "): ", 1, myArrList.size() + 1);
        String item = SafeInput.getNonZeroLenString(in, "Enter item to insert: ");
        myArrList.add(pos - 1, item);
        needsToBeSaved = true;
        System.out.println("Inserted: " + item + " at position " + pos);
    }

    private static void moveItem() {
        if (myArrList.isEmpty()) {
            System.out.println("List is empty — nothing to move.");
            return;
        }

        printListNumbered();

        int from = SafeInput.getRangedInt(in,
                "Enter item number to move: ", 1, myArrList.size()) - 1;

        int to = SafeInput.getRangedInt(in,
                "Enter new position: ", 1, myArrList.size()) - 1;

        String temp = myArrList.remove(from);
        myArrList.add(to, temp);

        needsToBeSaved = true;
        System.out.println("Item moved.");
    }

    private static void clearList() {
        myArrList.clear();
        needsToBeSaved = true;
        System.out.println("List cleared.");
    }
    private static void printList() {
        if (myArrList.isEmpty()) {
            System.out.println("The list is empty.");
        } else {
            System.out.println("\n--- Current List ---");
            for (String s : myArrList) {
                System.out.println(s);
            }
        }
    }

    private static boolean quitProgram() {
        if (needsToBeSaved) {
            boolean save = SafeInput.getYNConfirm(in,
                    "You have unsaved changes. Save before quitting?");
            if (save) saveList();
        }

        return SafeInput.getYNConfirm(in, "Are you sure you want to quit?");
    }


    private static void openList() {
        if (needsToBeSaved) {
            boolean save = SafeInput.getYNConfirm(in,
                    "Current list has unsaved changes. Save first?");
            if (save) saveList();
        }

        String filename = SafeInput.getNonZeroLenString(in,
                "Enter filename to open (without .txt): ") + ".txt";

        try {
            Scanner file = new Scanner(new File(filename));
            myArrList.clear();

            while (file.hasNextLine()) {
                myArrList.add(file.nextLine());
            }
            file.close();

            currentFilename = filename;
            needsToBeSaved = false;

            System.out.println("Loaded: " + filename);

        } catch (IOException e) {
            System.out.println("Error: Cannot open file.");
        }
    }

    private static void saveList() {
        if (currentFilename == null) {
            currentFilename = SafeInput.getNonZeroLenString(in,
                    "Enter filename to save (without .txt): ") + ".txt";
        }

        try {
            PrintWriter out = new PrintWriter(currentFilename);

            for (String item : myArrList) {
                out.println(item);
            }
            out.close();

            needsToBeSaved = false;
            System.out.println("Saved to: " + currentFilename);

        } catch (IOException e) {
            System.out.println("Error: Cannot save file.");
        }
    }
    private static void displayList() {
        System.out.println("\n=== CURRENT LIST ===");
        if (myArrList.isEmpty()) {
            System.out.println("[Empty]");
        } else {
            for (int i = 0; i < myArrList.size(); i++) {
                System.out.printf("%d: %s%n", i + 1, myArrList.get(i));
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("A – Add an item");
        System.out.println("D – Delete an item");
        System.out.println("I – Insert an item");
        System.out.println("M – Move an item");
        System.out.println("C – Clear the list");
        System.out.println("O – Open file");
        System.out.println("S – Save file");
        System.out.println("V – View the list");
        System.out.println("Q – Quit");
    }

    private static void printListNumbered() {
        if (myArrList.isEmpty()) {
            System.out.println("[Empty]");
            return;
        }

        System.out.println("\n--- Numbered List ---");
        for (int i = 0; i < myArrList.size(); i++) {
            System.out.printf("%d: %s%n", i + 1, myArrList.get(i));
        }
    }
}
