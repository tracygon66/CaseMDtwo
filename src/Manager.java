import entites.User;
import exceptions.UserNotFoundException;

import java.util.List;

public interface Manager {
    void add();
    void showList();
    void delete();
    void update();
    void search();
    void saveDataToFile();
    void loadDataFromFile();



    User findUserById(String id) throws UserNotFoundException;




    List<User> searchUsers(String keyword) throws UserNotFoundException;
}