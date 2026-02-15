import inventory.controller.AdminController;
import inventory.controller.CustomerController;
import inventory.controller.StaffController;

import java.util.Scanner;

public class InventoryApplication {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        AdminController ac=new AdminController();
        StaffController sc=new StaffController();
        CustomerController cc=new CustomerController();

        boolean flag=true;
        while(flag){
            System.out.println("\n****** ******* ******* INVENTORY MANAGEMENT SYSTEM ******** ********* *******");
            System.out.print("1.Admin Menu\n2.Staff Menu\n3.Customer Menu\n4.Exit\n5.Enter Your Choice:");
            int c=input.nextInt();
            switch(c){
                case 1: ac.adminPage();break;
                case 2: sc.staffpage(); break;
                case 3: cc.customerPage(); break;
                case 4:  flag=false;break;
                default:System.out.println("Wrong Choice");
            }
        }
    }
}