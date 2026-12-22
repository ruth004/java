package DiaryApp.src;

import java.util.Scanner;

public class MainApplication {

    private static Diary diary;
    private static Diaries diaries = new Diaries();

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Diary App");

        while (true) {
            System.out.println("""
                    1. Create Diary
                    2. Unlock Diary
                    3. Lock Diary
                    4. Add Entry
                    5. Find Entry by Id
                    6. Update Entry
                    7. Delete Entry
                    8. Exit
                    """);
            System.out.print("Enter option: ");
            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    System.out.print("Enter username: ");
                    String username = scanner.nextLine();
                    System.out.print("Enter password: ");
                    String password = scanner.nextLine();
                    diaries.add(username, password);
                    diary = diaries.findByUsername(username);
                    System.out.println("Diary created!");
                    break;

                case 2:
                    System.out.print("Enter username: ");
                    String unlockUsername = scanner.nextLine();
                    System.out.print("Enter password: ");
                    String unlockPassword = scanner.nextLine();
                    diary = diaries.findByUsername(unlockUsername);
                    diary.unlockDiary(unlockPassword);
                    System.out.println("Diary unlocked!");
                    break;

                case 3:
                    diary.lockDiary();
                    System.out.println("Diary locked!");
                    break;

                case 4:
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter body: ");
                    String body = scanner.nextLine();
                    diary.createEntry(title, body);
                    System.out.println("Entry added!");
                    break;

                case 5:
                    System.out.print("Enter entry ID: ");
                    int findId = scanner.nextInt();
                    scanner.nextLine();
                    boolean found = diary.findEntryById(findId);
                    System.out.println("Entry found: " + found);
                    break;

                case 6:
                    System.out.print("Enter entry ID: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter new title: ");
                    String newTitle = scanner.nextLine();
                    System.out.print("Enter new body: ");
                    String newBody = scanner.nextLine();
                    diary.updateEntry(updateId, newTitle, newBody);
                    System.out.println("Entry updated!");
                    break;

                case 7:
                    System.out.print("Enter entry ID: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();
                    diary.deleteEntry(deleteId);
                    System.out.println("Entry deleted!");
                    break;

                case 8:
                    System.out.println("Goodbye!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
    }
}
