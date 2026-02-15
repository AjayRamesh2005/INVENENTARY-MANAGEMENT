package inventory.controller;

import inventory.entity.Profile;
import inventory.enums.UserRole;
import inventory.repository.UserRepository;

import java.net.StandardSocketOptions;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AuthController {

    Scanner input=new Scanner(System.in);

    public void registerUser(UserRole userRole){
        Profile prefile=new Profile();
        System.out.print("Enter Your Name:");
        String name=input.next();
        System.out.print("Enter Your Email:");
        String email=input.next();
        System.out.print("Enter Your Password:");
        String pass=input.next();
        UserRepository.addUser(new Profile(name,email,pass,userRole));
        System.out.println("Please Login To Continue");
    }

    public Profile login(UserRole userRole){

        ArrayList<Profile> users=UserRepository.getUsers();
        System.out.print("Enter Your Email:");
        String email=input.next();
        System.out.print("Enter Your Password:");
        String pass=input.next();

        for(int i=0;i<users.size();i++){
            Profile user=users.get(i);
            if(user.getEmail().equals(email)){
                if(user.getPassword().equals(pass)){
                    if(user.getUserRole()==userRole){
                        System.out.println("Login Successful");
                        return user;
                    }
                    System.out.println("Role Mismatch retry");
                    return null;
                }
                System.out.println("Password Mismatch retry");
                return null;
            }
        }
        System.out.println("User Does not exist");
        return null;
    }


}
