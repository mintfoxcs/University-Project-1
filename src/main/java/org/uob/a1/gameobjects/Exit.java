package org.uob.a1.gameobjects;

public class Exit {

    private String name;
    private Room destination;
    private boolean locked;
    private Room source;
    private Item item;

    
    //Constructor
    public Exit(String name, Room destination, boolean locked, Room source, Item item) {
        this.name = name;
        this.destination = destination;
        this.locked = locked;
        this.source = source;
        this.item = item;
    }

    //Getters + Setters
    public String getName() {
        return name;
    }

    public Room getDestination() {
        return destination;
    }

    public boolean getLocked() {
        return locked;
    }

    public void setLocked(boolean locked) {
        this.locked = locked;
    }

    public Room getSource() {
        return source;
    }

    public void setSource(Room source) {
        this.source = source;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }



    
}
