package org.uob.a1.gameobjects;
import java.util.ArrayList;

public class Room {

    private String name;
    private String description;
    private ArrayList<Exit> exits = new ArrayList<>();
    private ArrayList<Npc> Npc = new ArrayList<>();
    private ArrayList<Item> items = new ArrayList<>();

    //constuctor
    public Room(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String toString()
    {
        return "lol";
    }
    
    //Add + Remove methods
    public void addExit(Exit exit) {
        exits.add(exit);
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void addNpc(Npc npc) {
        Npc.add(npc);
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

    public Npc getNpc()
    {
        for(int i = 0; i < Npc.size(); i++) {
            if(Npc.get(i).getName().equalsIgnoreCase(name)) {
                return Npc.get(i);
            }
        }
        return null;
    }

    
}
