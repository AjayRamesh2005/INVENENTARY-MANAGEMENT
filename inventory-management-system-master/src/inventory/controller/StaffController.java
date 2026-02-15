package inventory.controller;

import inventory.entity.Item;
import inventory.entity.Order;
import inventory.entity.Profile;
import inventory.enums.UserRole;
import inventory.repository.InventoryRepository;

import java.util.List;
import java.util.Scanner;

public class StaffController {
    Scanner input=new Scanner(System.in);
    AuthController auth=new AuthController();
    CommonFunctions cf=new CommonFunctions();


    Profile user;

    public void staffpage(){
        boolean flag=true;
        while(flag){
            System.out.println("\n****** ******* ******* STAFF PAGE ******** ********* *******");
            System.out.print("1.signup\n2.login\n3.Exit\nEnter YOur Choice:");
            int c=input.nextInt();
            switch(c){
                case 1: auth.registerUser(UserRole.STAFF); break;
                case 2: user= auth.login(UserRole.STAFF);if(user!=null){staffMenu();} break;
                case 3:flag=false;break;
                default:System.out.println("Wrong Choice");
            }
        }
    }



    public void staffMenu(){
        boolean flag=true;
        while(flag){
            System.out.println("\n****** ******* ******* STAFF MENU ******** ********* *******");
            System.out.print("1.Add Item\n2.Update Stock\n3.View Invetory\n4.Exit\nEnter Your Choice:");
            int c=input.nextInt();
            switch(c){
                case 1: cf.addItem(); break;
                case 2: cf.updateItem(); break;
                case 3: cf.viewInventory(); break;
                case 4:flag=false;
                default:System.out.println("Wrong Choice");
            }
        }
    }


    public void updateStock(){
        System.out.print("Enter Item Id:");
        int id=input.nextInt();
        System.out.print("Enter Item stockLevel:");
        int level=input.nextInt();
        boolean flag=true;
        List<Item> items=InventoryRepository.getItems();
        for(int i=0;i<items.size();i++){
            if(items.get(i).getItemId()==id){
                flag=false;
                items.get(i).setStockLevel(level);
                break;
            }
        }
        if(!flag){
            System.out.println("Stock Updated Succcessfully");
        }
        else{
            System.out.println("Item not found");
        }
    }



}
