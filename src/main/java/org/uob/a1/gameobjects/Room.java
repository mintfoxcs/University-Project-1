package org.uob.a1.gameobjects;
import java.util.ArrayList;

public class Room {

    private String name;
    private String description;
    private ArrayList<Exit> exits = new ArrayList<>();
    private ArrayList<Npc> npcs = new ArrayList<>();
    private ArrayList<Item> items = new ArrayList<>();

    //Constuctor
    public Room(String name, String description) {
        this.name = name;
        this.description = description;
    }

    //Printing room information
    public String toString() {
        String allExits = "";
        for(int i = 0; i < exits.size(); i++) {
            allExits = allExits + exits.get(i).getName() + ", ";
        }

        String allItems = "";
        for(int i = 0; i < items.size(); i++) {
            allItems = allItems + items.get(i).getName() + ", ";
        }

        String allNpcs = "";
        for(int i = 0; i < npcs.size(); i++) {
            allNpcs = allNpcs + npcs.get(i).getName() + ", ";
        }
        
        return "NAME: " + name + "\n" + "DESCRIPTION: " + description + "\n" + "EXITS: " + allExits + "\n" + "ITEMS: " + allItems + "\n" + "NPCS: " + allNpcs;
    }
    
    //Add + Remove methods
    public void addExit(Exit exit) {
        exits.add(exit);
        exit.setSource(this);
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void addNpc(Npc npc) {
        npcs.add(npc);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    //Getter methods
    public Exit getExit(String name) {
        for(int i = 0; i < exits.size(); i++) {
            if(exits.get(i).getName().equalsIgnoreCase(name)) {
                return exits.get(i);
            }
        }
        return null;
    }

    public Item getItem(String name) {
        for(int i = 0; i < items.size(); i++) {
            if(items.get(i).getName().equalsIgnoreCase(name)) {
                return items.get(i);
            }
        }
        return null;
    }

    public Npc getNpc(String name)
    {
        for(int i = 0; i < npcs.size(); i++) {
            if(npcs.get(i).getName().equalsIgnoreCase(name)) {
                return npcs.get(i);
            }
        }
        return null;
    }

    public String getName() {
        return name;
    }
}
