import entites.User;
import exceptions.UserNotFoundException;

import validate.UserValidator;

import java.io.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;


public class UserManager implements Manager {
    private final ArrayList<User> users;
    private final Scanner scanner = new Scanner(System.in);

    private final String FILE_NAME = "File.csv";

    public UserManager() {
        this.users = new ArrayList<>();
        loadDataFromFile();
        if (users.isEmpty()) {

            users.add(new User("0001", "Today", "Today@gmail.com", "666666", "0899999999", BigDecimal.valueOf(888888000000000.11)));
            users.add(new User("0002", "SpaceX", "SpaceX@gmail.com", "999999", "0866666666", BigDecimal.valueOf(888888888888897.21)));
            saveDataToFile();
        }
    }
    @Override
    public void add() {
        System.out.println("Add New User: ");
        Scanner scanner = new Scanner(System.in);

        String id = null;
        String name = null;
        String email = null;
        String password = null;
        String phoneNumber = null;
        BigDecimal balance = BigDecimal.ZERO;

        while (true) {
            System.out.print("Choose An Option: ");
            System.out.println("1. Add New ID");
            System.out.println("2. Add New Name");
            System.out.println("3. Add New Email");
            System.out.println("4. Add New Password");
            System.out.println("5. Add New Phone Number");
            System.out.println("6. Add New Balance");
            System.out.println("7. Back To Main Menu");
            System.out.print("0. Exit");


            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("Enter New ID: ");
                    String inputID = scanner.nextLine();

                    if (UserValidator.isValidId(inputID)) {
                        id = inputID;
                        System.out.println("ID saved.");
                    } else System.out.println("Invalid ID");
                    break;
                case "2":
                    System.out.println("Enter New Name: ");
                    String inputName = scanner.nextLine();
                    if (UserValidator.isValidName(inputName)) {
                        name = inputName;
                        System.out.println("Name saved. ");
                    } else System.out.println("Invalid Name");
                    break;
                case "3":
                    System.out.println("Enter New Email: ");
                    String inputEmail = scanner.nextLine();
                    if (UserValidator.isValidEmail(inputEmail)) {
                        email = inputEmail;
                        System.out.println("Email saved. ");
                    } else System.out.println("Invalid Email");
                    break;
                case "4":
                    System.out.println("Enter New Password: ");
                    String inputPassword = scanner.nextLine();
                    if (UserValidator.isValidPassword(inputPassword)) {
                        password = inputPassword;
                        System.out.println("Password saved. ");
                    } else System.out.println("Invalid Password");
                    break;
                case "5":
                    System.out.println("Enter New Phone Number: ");
                    String inputPhoneNumber = scanner.nextLine();
                    if (UserValidator.isValidUserPhoneNumber(inputPhoneNumber)) {
                        phoneNumber = inputPhoneNumber;
                        System.out.println("Phone number saved. ");
                    } else {
                        System.out.println("Invalid Phone Number");
                    }
                    break;
                case "6":
                    System.out.println("Enter New Balance: ");
                    try {
                        String inputBalance = scanner.nextLine();
                        BigDecimal b = new BigDecimal(inputBalance);
                        if (b.compareTo(BigDecimal.ZERO) >= 0) {
                            balance = b;
                            System.out.println("Balance saved. ");
                        } else {
                            System.out.println("Invalid Balance");
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid Balance");
                    }

                    break;
                case "0":
                    if (id != null && name != null && email != null &&
                            password != null && phoneNumber != null &&
                            balance != null && balance.compareTo(BigDecimal.ZERO) >= 0) {
                        User newUser = new User(id, name, email, password, phoneNumber, balance);
                        users.add(newUser);
                        System.out.println("New User created successfully. ");

                        saveDataToFile();
                        System.out.println("New data saved to file successfully.");
                        return;
                    } else {
                        System.out.println("You Must Complete 6 Step Before Finish!");
                        break;
                    }
                case "7":
                    System.out.println("Back To Main Menu");
                    return;


            }

        }

    }

    @Override
    public void showList() {
        if (users.isEmpty()) {
            System.out.println("Users list is empty!");
            return;
        }

        String line = "+--------+-----------------+---------------------------+------------+--------------+--------------+";
        String format = "| %-6s | %-15s | %-25s | %-10s | %-12s | %-30s %n";

        System.out.println(line);
        System.out.printf(format, "ID", "Name", "Email", "Password", "Phone", "Balance");
        System.out.println(line);

        for (User u : users) {
            System.out.printf(format,
                    u.getId(),
                    u.getName(),
                    u.getEmail(),
                    u.getPassword(),
                    u.getPhoneNumber(),
                    u.getBalance()
            );
        }

        System.out.println(line);


    }

    @Override
    public void delete() {
        System.out.println("Enter ID to Delete: ");
        String id = scanner.nextLine();
        try {
            User user = findUserById(id);
            users.remove(user);
            saveDataToFile();
            System.out.println("User deleted successfully. ");
        }catch (UserNotFoundException e){
            System.out.println(e.getMessage());
        }
    }
    @Override
    public void update() {
        System.out.print("Enter ID to update: ");
        String id = scanner.nextLine();

        try {
            User userToUpdate = findUserById(id);
            System.out.println("Found User: " + userToUpdate);
            System.out.println("---Updating User ----");

            //Update ID
            System.out.println("Enter New ID (Leave empty to keep current):");
            String newId = scanner.nextLine();
            if (!newId.isEmpty()) {
                if (newId.matches("^[a-zA-Z0-9]+$")) {
                    userToUpdate.setId(newId);
                } else {
                    System.out.println("Invalid ID ! Only Letters and Numbers Allowed!");
                }
            }
            //Update Name
            System.out.println("Enter New Name (Leave empty to keep current):");
            String newName = scanner.nextLine();
            if (!newName.isEmpty()){
                if (newName.matches("^[a-zA-Z]+$")) {

                    userToUpdate.setName(newName);
                }else {
                    System.out.println("Invalid Name ! Only Letters allowed.");
                }
                }

            //Update Email
            System.out.println("Enter New Email (Leave empty to keep current):");
            String newEmail = scanner.nextLine();
            if (!newEmail.isEmpty()){
                if (newEmail.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
                    userToUpdate.setEmail(newEmail);
                }else{
                    System.out.println("Invalid Email format!");
                }
            }


            //Update Password
            System.out.println("Enter New Password (Leave empty to keep current):");
            String newPassword = scanner.nextLine();
            if (!newPassword.isEmpty()){
                if (newPassword.length() >= 6 && !newPassword.contains(" ")){
                    userToUpdate.setPassword(newPassword);
                }else {
                    System.out.println("Password must be 6 characters and no space!");
                }
            }

            //Update Phone
            System.out.println("Enter New Phone Number (Leave empty to keep current):");
            String newPhoneNumber = scanner.nextLine();
            if (!newPhoneNumber.isEmpty()){
               if (UserValidator.isValidUserPhoneNumber(newPhoneNumber)){
                   userToUpdate.setPhoneNumber(newPhoneNumber);

                }else {
                    System.out.println("Phone Number must contain 10->11 digits!");
                }
               }

            //Update Balance
            System.out.println("Enter New Balance (Leave empty to keep current):");
            String balanceInput = scanner.nextLine();
            if (balanceInput.isEmpty()){
                System.out.println("No input -> keep current balance!");
            }else {
                if (UserValidator.isValidUserBalance(balanceInput)){
                    try {
                        BigDecimal newBalance = new BigDecimal(balanceInput);
                        if (newBalance.compareTo(BigDecimal.ZERO) >= 0){
                            userToUpdate.setBalance(newBalance);
                            System.out.println("Balance updated successfully!");
                        }else {
                            System.out.println("Balance cannot be negative!");
                        }
                    }catch (NumberFormatException e){
                        System.out.println("Invalid Balance format!");
                    }
                }else {
                    System.out.println("Invalid Balance format!");
                }
            }
            saveDataToFile();
            System.out.println("User updated successfully.");
        }catch (UserNotFoundException e){
            System.out.println("User failed:" + e.getMessage());
        }
    }

    @Override
    public void search() {
        System.out.println("Choose Method: ");
        System.out.print("1.Search by ID: ");
        System.out.print("2.Search by Name: ");
        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid choice.");
            return;
        }
        if (choice == 1) {
            System.out.println("Enter New ID to search: ");
            String id = scanner.nextLine();
            try {
                User user = findUserById(id);
                System.out.println("Result:" + user);
            } catch (UserNotFoundException e) {
                System.out.println(e.getMessage());
            }
        } else if (choice == 2) {
            System.out.println("Enter New Name to search: ");
            String keyword = scanner.nextLine().toLowerCase();
            boolean found = false;
            for (User u : users) {
                if (u.getName().toLowerCase().contains(keyword)) {
                    System.out.println(u);
                    found = true;
                }
            }
            if (!found) System.out.println("No such user found." + keyword);
        }
    }
    @Override
    public User findUserById(String id) throws UserNotFoundException {
        User userSeached = null;
        for (User user : users) {
            if (user.getId().equals(id)) {
                userSeached = user;
                break;
            }
        }
        if(userSeached == null) {
            throw new UserNotFoundException("User with ID" + id + " not found");

        }
        return userSeached;
    }

    @Override
    public void saveDataToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (User user : users) {
                String line = user.getId() + "|" + user.getName() + "|" + user.getEmail() + "|" + user.getPassword() + "|" + user.getPhoneNumber() + "|" + user.getBalance().toPlainString();
                writer.write(line);
                writer.newLine();
            }
            System.out.println("File saved to : " + new File(FILE_NAME).getAbsolutePath()+ "successfully! ");


        }catch (IOException e) {
            System.out.println("Error saving to file " + e.getMessage());
        }
        }

    @Override
    public void loadDataFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("File not found. Creating a new one. ");

            saveDataToFile();
            return;
        }
        try (BufferedReader reader = new BufferedReader((new FileReader(FILE_NAME)))){
            String line;
            while ((line = reader.readLine()) != null){
                String[] parts = line.split("\\|");
                if(parts.length == 6){
                    String id = parts[0].trim();
                    String name = parts[1].trim();
                    String email = parts[2].trim();
                    String password = parts[3].trim();
                    String phone = parts[4].trim();
                    BigDecimal balance = new BigDecimal(parts[5].trim());

                    User user = new User(id, name, email, password, phone, balance);
                    users.add(user);
                }
            }
            System.out.println("File loaded successfully from " + FILE_NAME + "!");
        }catch (IOException | NumberFormatException e){
            System.out.println("Error loading to file " + e.getMessage());
        }

    }


    @Override
    public List<User> searchUsers(String keyword) throws UserNotFoundException {
        List<User> result = new ArrayList<>();
        for (User user : users) {
            if (user.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(user);
            }
        }
        if (result.isEmpty()){
            throw new UserNotFoundException("User with name " + keyword + " not found");
        }
        return result;
    }
}