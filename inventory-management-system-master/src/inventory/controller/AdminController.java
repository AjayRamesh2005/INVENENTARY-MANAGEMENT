package inventory.controller;

import inventory.entity.Item;
import inventory.entity.Profile;
import inventory.enums.UserRole;
import inventory.repository.InventoryRepository;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class AdminController {
    Scanner input=new Scanner(System.in);
    AuthController auth=new AuthController();
    CommonFunctions cf=new CommonFunctions();

    Profile user;

    public void adminPage(){
        boolean flag=true;
        while(flag){
            System.out.println("\n****** ******* ******* ADMIN PAGE ******** ********* *******");
            System.out.print("1.signup\n2.login\n3.Exit\nEnter YOur Choice:");
            int c=input.nextInt();
            switch(c){
                case 1: auth.registerUser(UserRole.ADMIN); break;
                case 2: user= auth.login(UserRole.ADMIN);if(user!=null){adminmenu();} break;
                case 3:flag=false;break;
                default:System.out.println("Wrong Choice");
            }
        }
    }


    public void adminmenu(){
        boolean flag=true;
        while(flag){
            System.out.println("\n****** ******* ******* ADMIN MENU ******** ********* *******");
            System.out.print("1.View All \n2.Filter By Category\n3.Filter By supplier\n4.Filter By stock level\n5.Filter BY Date\n6.Add item\n7.Update Item\n8.Delete Item\n9.Exit\nEnter Your Choice:");
            int c=input.nextInt();
            switch(c){
                case 1: viewInventory(); break;
                case 2: filterByCategory(); break;
                case 3: filterBySupplier(); break;
                case 4: filterByStockLevel(); break;
                case 5: filterByDate(); break;
                case 6: cf.addItem(); break;
                case 7: cf.updateItem(); break;
                case 8: deleteItem(); break;
                case 9:flag=false;break;
                default:System.out.println("Wrong Choice");
            }
        }
    }

    public void viewInventory(){
        ArrayList<Item> items=InventoryRepository.getItems();
        for(Item i:items){
            System.out.println(i);
        }
    }

    public void filterByCategory(){
        ArrayList<Item> items=InventoryRepository.getItems();
        System.out.print("Enter the Category to filter:");
        String category=input.next();
        List<Item> fi=items.stream().filter((item)->item.getCategory().equals(category)).toList();
        for(Item i:fi){
            System.out.println(i);
        }
    }

    public void filterBySupplier(){
        ArrayList<Item> items=InventoryRepository.getItems();
        System.out.print("Enter the Supplier to filter:");
        String supplier=input.next();
        List<Item> fi=items.stream().filter((item)->item.getSupplier().equals(supplier)).toList();
        for(Item i:fi){
            System.out.println(i);
        }
    }

    public void filterByStockLevel(){
        ArrayList<Item> items=InventoryRepository.getItems();
        System.out.print("Enter the stock level:");
        int level=input.nextInt();
        System.out.print("1.Find Items That Have stock level Above "+level+"\n2.Find Items That Have stock level Below "+level+"\nEnter Your Choice:");
        int c=input.nextInt();
        boolean flag=true;
        switch(c){
            case 1:List<Item> fai=items.stream().filter((item)->item.getStockLevel()>=level).toList();
                for(Item i:fai){
                    flag=false;
                    System.out.println(i);
                }
                break;

            case 2:List<Item> fbi=items.stream().filter((item)->item.getStockLevel()<level).toList();
                for(Item i:fbi){
                    flag=false;
                    System.out.println(i);
                }
                break;
            default:System.out.println("Wrong Choice");
        }
        if(flag){
            System.out.println("No Items Available");
        }

    }

    public void filterByDate(){
        ArrayList<Item> items=InventoryRepository.getItems();
        System.out.print("Enter the Date(DD-MM-YYYY):");
        String inputdate=input.next();
        System.out.print("1.Find Items That updated after "+inputdate+"\n2.Find Items That updated before "+inputdate+"\nEnter Your Choice:");
        int c=input.nextInt();
        SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
        Date date;
        try{
            date = formatter.parse(inputdate);
        }catch(Exception e){
            System.out.println(e);
            return;
        }
        boolean flag=true;
        switch(c){
            case 1:List<Item> fai=items.stream().filter(item->item.getUpdatedDate().after(date)).toList();
                for(Item i:fai){
                    flag=false;
                    System.out.println(i);
                }
                break;

            case 2:List<Item> fbi=items.stream().filter(item->item.getUpdatedDate().before(date)).toList();
                for(Item i:fbi){
                    flag=false;
                    System.out.println(i);
                }
                break;
            default:System.out.println("Wrong Choice");
        }
        if(flag){
            System.out.println("No Items Available");
        }
    }

    public void deleteItem(){
        System.out.print("Enter Item Id:");
        int id=input.nextInt();
        List<Item> items=InventoryRepository.getItems();
        boolean flag=true;
        int j=-1;
        for(int i=0;i<items.size();i++){
            Item item=items.get(i);
            if(item.getItemId()==id){
                j=i;
                break;
            }
        }
        if(j!=-1){
            InventoryRepository.removeItem(j);
            System.out.println("Item Deleted Successfully");
        }
        else{
            System.out.println("Item Not Found");
        }
    }
}
