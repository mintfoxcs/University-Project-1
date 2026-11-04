package org.uob.a1.gameobjects;

public class Room {

    private String name;
    private String description;
    private ArrayList<Exit> exit = new ArrayList<>();
    private ArrayList<Npc> Npc = new ArrayList<>();
    private ArrayList<Items> items = new Arraylist<>();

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
        exit.add(exit);
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void addNpc(Npc npc) {
        Npc.add(npc);
    }

    public void removeItem() {
        items.remove(item);
    }

    //Geter methods
    public int getExit(String name) {
        for(int i = 0; i < exit.size(); i++) {
            if(exit.get(i) == name) {
                return exit.get(i);
            }
        }
        System.out.println("EXIT NOT IN THIS ROOM.");
    }

    public int getItem(String name) {
        for(int i = 0; i < Items.size(); i++) {
            if(item.get(i) == name) {
                return item.get(i);
            }
        }
        System.out.println("ITEM NOT FOUND IN INVENTORY.");
    }

    public int getNpc()
    {
        for(int i = 0; i < Npc.size(); i++) {
            if(Npc.get(i) == name) {
                return Npc.get(i);
            }
        }
        System.out.println("NPC NOT FOUND IN THIS ROOM.");
    }

    
}
