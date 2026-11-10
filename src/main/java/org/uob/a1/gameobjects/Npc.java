package org.uob.a1.gameobjects;

public class Npc {

    private String name;
    private String dialogue;

    //Constructor
    public Npc(String name, String dialogue) {
        this.name = name;
        this.dialogue = dialogue;
    }
    //Getter Methods
    public String getDialogue() {
        return this.dialogue;  
    }

    public String getName() {
        return this.name;
    }
}
