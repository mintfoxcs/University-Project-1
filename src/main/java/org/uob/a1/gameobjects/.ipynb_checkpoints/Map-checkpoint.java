package org.uob.a1.gameobjects;

public class Map {

    private Player player;
    private Room currentRoom;
    private Score currentScore;
    private boolean running;

    public Map(Room startingRoom) {
        currentRoom = startingRoom;
        player = new Player();
        currentScore = new Score();
        running = true;
    }

    public Map() {
        Room R0 = new Room("R0","1940. The first of many time periods you have visited.");
        Room R1 = new Room("R1","2500BC. ANCIENT EGYPT.");
        Room R2 = new Room("R2","66 MILLION YEARS AGO. PREHISTORIC ERA.");
        Room R3 = new Room("R3","1300. MEDIEVAL ERA.");
        Room R4 = new Room("R4","20000BC. ICE AGE.");
        Room R5 = new Room("R5","4019. THE FINAL BOSS AWAITS...");

        R0.addExit(new Exit("NORTH",R3,false));
        R0.addExit(new Exit("SOUTH",R1,false));
        R1.addExit(new Exit("NORTH",R0,false));
        R1.addExit(new Exit("EAST",R2,false));
        R2.addExit(new Exit("NORTH",R3,false));
        R2.addExit(new Exit("WEST",R1,false));
        R3.addExit(new Exit("SOUTH",R2,false));
        R3.addExit(new Exit("EAST",R0,false));
        R4.addExit(new Exit("EAST",R3,false));
        R5.addExit(new Exit("EAST",R0,false));

        Exit r0West = new Exit("WEST",R5,true);
        R0.addExit(r0West);
        Exit r3West = new Exit("WEST",R4,true);
        R3.addExit(r3West);

        Item Item0 = new Item("Item0","X",R0,"X","key",r0West);
        R2.addItem(Item0);
        r0West.setItem(Item0);
        
        Item Item1 = new Item("Item1","X",R3,"X","key",r3West);
        R1.addItem(Item1);
        r3West.setItem(Item1);
        
        Item Item2 = new Item("Item2","X",null,"X","misc",null);
        R3.addItem(Item2);
        
        Npc Boss = new Npc("Boss","X");
        R5.addNpc(Boss);

        currentRoom = startingRoom;
        player = new Player();
        currentScore = new Score();
        running = true;
    }

    public boolean isRunning() {
        return running;
    }

    public void setRunning(boolean running) {
        this.running = running;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    public void setCurrentRoom(Room room) {
        currentRoom = room;
    }

    public Player getPlayer() {
        return player;
    }

    public Score getScore() {
        return currentScore;
    }
}
