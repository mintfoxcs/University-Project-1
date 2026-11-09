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
        Room R0 = new Room("1940","You are deep in the trenches, amidst the beginning of the second world war. Gunshots pierce your ears, the freezing cold climate eats away at your flesh, and deathly screams of terror surround you. Better find your way out of this time period quick...");
        Room R1 = new Room("2500BC","Its bright. Very bright. As you adjust to your new environment, you realise you are in a treasure room full of glistening gold and dazzling diamonds. You see a crack of sunlight through the roof and climb on top of the treasure to hopefully be greeted to the dystopian present of 4019. Instead, you are surrounded by a sea of sand and find yourself in the desert, with pyriamids surrounding you everywhere you look. You realise you are in ancient egypt.");
        
        Room R2 = new Room("66 MILLION YEARS AGO. PREHISTORIC ERA","As you enter the new time zone, you are met with a loud THUD. again. THUD. again. THUD. Its etching closer and closer towards you. As you try to stay as still as you can, you fear for your life and wonder if this will be the end. All of a sudden, the thuds stop. Everything goes silent. Nothing. Until BANG! A ginormous green dinosaur comes bundling towards you at a rapid pace. Better not hang around in this era...");
        
        Room R3 = new Room("1300 AD. MEDIEVAL EUROPE","Walking around this new era, you realise you are inside a mysterious looking castle, packed with not-so-hidden chambers and rows of armour stands. As you go to continue further, one of the armour stands crashes onto the floor. You turn back to see what caused the disturbance. Nothing. 'I don't have a good feeling about this', you say, as your voice quivers with fear. You feel a cool breeze brush past the back of your neck. Maybe you have something I can use in here...");
        
        Room R4 = new Room("20,000BC. ICE AGE","As you enter this era, it feels familiar. Freezing cold, ice everywhere you can see, its just like your favourite film! Your attire isn't exactly approprite however, and you can't stay here long in just shorts and a t-shirt...");
        
        Room R5 = new Room("??","This is it");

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

        Item Item0 = new Item("Futuristic Key","X",R0,"X","key",r0West);
        R2.addItem(Item0);
        r0West.setItem(Item0);
        
        Item Item1 = new Item("Icy Key","X",R3,"X","key",r3West);
        R1.addItem(Item1);
        r3West.setItem(Item1);
        
        Item Item2 = new Item("Old Boot","X",null,"X","misc",null);
        R3.addItem(Item2);
        
        Npc Boss = new Npc("Boss","X");
        R5.addNpc(Boss);

        currentRoom = R0;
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
