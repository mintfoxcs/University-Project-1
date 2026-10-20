package org.uob.a1.gameobjects;

public class Npc {

    private String name;
    private String dialogue;

    //constructor
    public Npc(String name, String dialogue) {
        this.name = name;
        this.dialogue = dialogue;
    }
    //methods
    public String getDialogue()
    {
        return this.dialogue;  
    }

    public String getName()
    {
        return this.name;
    }
}
