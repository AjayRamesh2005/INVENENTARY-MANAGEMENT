package inventory.controller;

import inventory.entity.Item;
import inventory.repository.InventoryRepository;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class CommonFunctions {
    Scanner input=new Scanner(System.in);
    AuthController auth=new AuthController();

    public void addItem(){
        System.out.print("Enter Item Name:");
        String name=input.next();
        System.out.print("Enter Item price:");
        double price=input.nextDouble();
        System.out.print("Enter Item category:");
        String category=input.next();
        System.out.print("Enter Item supplier:");
        String supplier=input.next();
        System.out.print("Enter Item stockLevel:");
        int level=input.nextInt();
        InventoryRepository.addItem(new Item(name,price,category,supplier,level));
        System.out.println("Item Added Successfully");
    }


    public void viewInventory(){
        ArrayList<Item> items=InventoryRepository.getItems();
        for(Item i:items){
            System.out.println(i);
        }
    }

    public void updateItem(){
        System.out.print("Enter Item Id:");
        int id=input.nextInt();
        System.out.print("Enter Item Name:");
        String name=input.next();
        System.out.print("Enter Item price:");
        double price=input.nextDouble();
        System.out.print("Enter Item category:");
        String category=input.next();
        System.out.print("Enter Item supplier:");
        String supplier=input.next();
        System.out.print("Enter Item stockLevel:");
        int level=input.nextInt();
        boolean flag=true;
        List<Item> items=InventoryRepository.getItems();
        for(int i=0;i<items.size();i++){
            if(items.get(i).getItemId()==id){
                flag=false;
                items.get(i).setName(name);
                items.get(i).setCategory(category);
                items.get(i).setPrice(price);
                items.get(i).setSupplier(supplier);
                items.get(i).setStockLevel(level);
                items.get(i).setUpdatedDate(new Date());
                break;
            }
        }
        if(!flag){
            System.out.println("Item Updated Succcessfully");
        }
        else{
            System.out.println("Item not found");
        }
    }

}
