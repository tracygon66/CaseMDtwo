package validate;

import java.math.BigDecimal;

public class UserValidator {

    //ID khong rong
    public static boolean isValidId(String inputID) {
        return inputID != null && !inputID.trim().isEmpty();
    }

    //Name khong rong
    public static boolean isValidName(String inputName) {
        return inputName != null && !inputName.trim().isEmpty();
    }

    //Email: Dung format ---@---.---
    public static boolean isValidEmail(String inputEmail) {
        if (inputEmail == null || inputEmail.trim().isEmpty()) {
            return false;
        }
        return inputEmail.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    }
    //Password
    public static boolean isValidPassword(String inputPassword) {
        if (inputPassword == null || inputPassword.trim().isEmpty()){
            return false;
        }
        return inputPassword.length() >= 6 && !inputPassword.contains(" ");

    }

    //Phone : chi so, 10-11 ky tu
    public static boolean isValidUserPhoneNumber(String inputPhoneNumber) {
        if (inputPhoneNumber == null || inputPhoneNumber.trim().isEmpty()) {
            return false;
        }
        return inputPhoneNumber.matches("^[0-9]{10,11}$");

    }

    //Balance : >=0
    public static boolean isValidUserBalance(String inputBalance) {
        if (inputBalance == null || inputBalance.trim().isEmpty()){
            return false;
        }
        try {
            BigDecimal balance = new BigDecimal(inputBalance);
            return balance.compareTo(BigDecimal.ZERO) >= 0;
        } catch (NumberFormatException e){
            return false;
        }

    }

    public static boolean isValidPhoneNumber(String inputPhoneNumber) {
        return inputPhoneNumber != null && !inputPhoneNumber.trim().isEmpty();
    }
}