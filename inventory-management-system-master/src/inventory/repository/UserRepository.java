package inventory.repository;

import inventory.entity.Profile;
import inventory.enums.UserRole;

import java.util.ArrayList;
import java.util.Arrays;

public class UserRepository {
    public static ArrayList<Profile> users=new ArrayList<>(Arrays.asList(
            new Profile("vasu","vasu@gmail.com","123", UserRole.ADMIN),
            new Profile("staff","staff@gmail.com","123", UserRole.STAFF),
            new Profile("cus","cus@gmail.com","123", UserRole.CUSTOMER)
    ));

    public static ArrayList<Profile> getUsers() {
        return users;
    }

    public static void addUser(Profile user) {
        UserRepository.users.add(user);
    }
}
