import entites.User;

import java.io.File;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        UserManager userManager = new UserManager();



        while (true) {
            printMainMenu();
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    userManager.add();
                    break;
                case 2:
                    userManager.showList();
                    break;
                case 3:
                    userManager.search();
                    break;
                case 4:
                    userManager.delete();
                    break;
                case 5:
                    userManager.update();
                    break;
                case 0:
                    System.out.println("Saving data....");
                    userManager.saveDataToFile();

                    System.out.println("Data has been saved successfully.");
                    System.out.println("Exiting... GoodBye!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Try again!");
                    System.exit(0);
            }
        }
    }
    private static void printMainMenu() {
        System.out.println("Welcome to GonUni!");
        System.out.println("1. Add User");
        System.out.println("2. Showlist User");
        System.out.println("3. Search User");
        System.out.println("4. Delete User");
        System.out.println("5. Update User");
        System.out.println("0. Exit");

        System.out.println("----------------");
        System.out.println("Enter your choice");
    }

}

