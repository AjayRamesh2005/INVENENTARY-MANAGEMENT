package inventory.repository;

import inventory.entity.Item;

import java.util.ArrayList;
import java.util.Arrays;

public class InventoryRepository {

    private static ArrayList<Item> items=new ArrayList<>(Arrays.asList(new Item("kit kat",30.0,"biscuit","Ravi",10),
                                                       new Item("string",20.0,"soft drink","kumar",30)
                                                        ));


    public static ArrayList<Item> getItems() {
        return items;
    }

    public static void addItem(Item item) {
        InventoryRepository.items.add(item);
    }

    public static void setItems(ArrayList<Item> items) {
        InventoryRepository.items = items;
    }

    public static void removeItem(int i){
        InventoryRepository.items.remove(i);
    }
}
