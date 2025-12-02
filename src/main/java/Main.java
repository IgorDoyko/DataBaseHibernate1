import model.User;
import service.UserServiceImpl;

public class Main {
    public static void main(String[] args) {

        UserServiceImpl userServiceImpl = new UserServiceImpl();
        userServiceImpl.createUsersTable();

        userServiceImpl.saveUser("Igor", "Doyko", (byte) 36);
        userServiceImpl.saveUser("Sergey", "Lubenniy", (byte) 36);
        userServiceImpl.saveUser("Maxim", "Antropov", (byte) 32);
        userServiceImpl.saveUser("Elena", "Syrkina", (byte) 48);

        for (User user : userServiceImpl.getAllUsers()) {
            System.out.println(user);
        }

        userServiceImpl.removeUserById(2);
        userServiceImpl.cleanUsersTable();
        userServiceImpl.dropUsersTable();
    }
}