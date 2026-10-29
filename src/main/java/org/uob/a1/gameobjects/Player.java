package org.uob.a1.gameobjects;

public class Player { 

    private ArrayList<Item> items = new ArrayList<>();


    // methods
    public void addItem(Item item) {
        items.add(item);        
    }

    public String getAllItems() {
        return items;
            

    public String getItem(Item item) {
        for(i = 0; i < items.size(); i++) {
            if(items.get(i) == item) {
                return items.get(i);
            }
        }
        System.out.println("ITEM NOT FOUND.");
    }

    public String getInventory() {
        for(i = 0; i < items.size(); i++) {
            return items.get(i)) + ". ";
    }
}
