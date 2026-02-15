package inventory.controller;

import inventory.entity.Item;
import inventory.entity.Order;
import inventory.entity.Profile;
import inventory.enums.UserRole;
import inventory.repository.InventoryRepository;
import inventory.repository.UserRepository;

import java.util.List;
import java.util.Scanner;

public class CustomerController {
    Scanner input=new Scanner(System.in);
    AuthController auth=new AuthController();

    Profile user;

    public void customerPage(){
        boolean flag=true;
        while(flag){
            System.out.println("\n****** ******* ******* CUSTOMER PAGE ******** ********* *******");
            System.out.print("1.signup\n2.login\n3.Exit\nEnter Your Choice:");
            int c=input.nextInt();
            switch(c){
                case 1: auth.registerUser(UserRole.CUSTOMER); break;
                case 2: user= auth.login(UserRole.CUSTOMER);if(user!=null){customerMenu();} break;
                case 3:flag=false;break;
                default:System.out.println("Wrong Choice");
            }
        }
    }


    public void customerMenu(){
        boolean flag=true;
        while(flag){
            System.out.println("\n****** ******* ******* CUSTOMER MENU ******** ********* *******");
            System.out.print("1.view Profile\n2.Edit Profile\n3.View Items\n4.place order\n5.order histroy\n6.order status\n.7.Exit\nEnter Your Choice:");
            int c=input.nextInt();
            switch(c){
                case 1:System.out.println("Your Profile: "+user.toString()); break;
                case 2: editProfile(); break;
                case 3: viewItems(); break;
                case 4: placeOrder(); break;
                case 5: orderHistroy(); break;
                case 6: viewActiveOrder(); break;
                case 7:flag=false;break;
                default:System.out.println("Wrong Choice");
            }
        }
    }

    public void editProfile(){
        System.out.print("Enter Your Name:");
        String name=input.next();
        System.out.print("Enter Your Email:");
        String email=input.next();
        System.out.print("Enter Your Password:");
        String pass=input.next();
        List<Profile> users= UserRepository.getUsers();
        for(Profile i:users){
            if(i.getUserId()==user.getUserId()){
                i.setPassword(pass);
                i.setUserName(name);
                i.setEmail(email);
            }
        }
    }


    public void viewItems(){
        System.out.println("--------Inventory Items--------");
        List<Item> items= InventoryRepository.getItems();
        List<Item> fi=items.stream().filter(item->item.getStockLevel()>0).toList();
        for(Item i:fi){
            System.out.println(i);
        }
    }


    public void placeOrder(){
        List<Item> items= InventoryRepository.getItems();
        boolean flag=true;
        while(flag){
            System.out.print("Enter the itemId:");
            int id=input.nextInt();
            System.out.print("Enter the Quantity: ");
            int qty=input.nextInt();
            for(int i=0;i<items.size();i++){
                if(items.get(i).getItemId()==id){
                    if(items.get(i).getStockLevel()>=qty){
                        items.get(i).setStockLevel(items.get(i).getStockLevel()-qty);
                        user.addOrder(new Order(items.get(i).getItemId(),qty,items.get(i).getPrice(),items.get(i).getPrice()*qty));
                    }
                    else{
                        System.out.println("Quantity must in stock level");
                    }
                }
            }
            System.out.print("Want to order More Items(y/n): ");
            char o=input.next().charAt(0);
            if(o=='n'){
                flag=false;
            }
        }
        System.out.print("Order Placed SuccessFully");
    }


    public void orderHistroy(){
        boolean flag=true;
        System.out.println("*** *** Order Histroy *** ***");
        for(Order i:user.getOrders()){
            flag=false;
            System.out.println(i);
        }
        if(flag){
            System.out.println("No Orders Available");
        }
    }

    public void viewActiveOrder(){
        boolean flag=true;
        System.out.println("*** *** Order Histroy *** ***");
        for(Order i:user.getOrders()){
           if(i.getStatus().equals("active")){
               flag=false;
               System.out.println(i);
           }
        }
        if(flag){
            System.out.println("No Orders Available");
        }
    }


}
