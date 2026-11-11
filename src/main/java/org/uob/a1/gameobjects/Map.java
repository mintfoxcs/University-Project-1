package org.uob.a1.gameobjects;
import java.util.ArrayList;

public class Map {

    private Player player;
    private Room currentRoom;
    private Score currentScore;
    private boolean running;
    private ArrayList<String> visited = new ArrayList<>();

    //Constructor
    public Map(Room startingRoom) {
        currentRoom = startingRoom;
        player = new Player();
        currentScore = new Score();
        running = true;
    }

    //Initialising the map
    public Map() {
        Room R0 = new Room("LONDON","You are deep in the trenches, amidst the beginning of the second world war. Gunshots pierce your ears, the freezing cold climate eats away at your flesh, and deathly screams of terror surround you. You hear a faint 'ARRRGH!' to the west. I wonder if that's the way out...");
        Room R1 = new Room("ANCIENT EGYPT","Its bright. Very bright. As you adjust to your new environment, you realise you are in a treasure room full of glistening gold and dazzling diamonds. You see a crack of sunlight through the roof and climb on top of the treasure to hopefully be greeted to the dystopian present of 4019. Instead, you are surrounded by a sea of sand and find yourself in the desert, with pyriamids surrounding you everywhere you look. You realise you are in ancient egypt.");
        
        Room R2 = new Room("PREHISTORIC ERA","As you enter the new time zone, you are met with a loud THUD. again. THUD. again. THUD. Its etching closer and closer towards you. As you try to stay as still as you can, you fear for your life and wonder if this will be the end. All of a sudden, the thuds stop. Everything goes silent. Nothing. Until BANG! A ginormous green dinosaur comes bundling towards you at a rapid pace. Better not hang around in this era...");
        
        Room R3 = new Room("MEDIEVAL EUROPE","Walking around this new era, you realise you are inside a mysterious looking castle, packed with not-so-hidden chambers and rows of armour stands. As you go to continue further, one of the armour stands crashes onto the floor. You turn back to see what caused the disturbance. Nothing. 'I don't have a good feeling about this', you say, as your voice quivers with fear. You feel a cool breeze brush past the back of your neck. Maybe you have something I can use in here...");
        
        Room R4 = new Room("ICE AGE","As you enter this era, it feels familiar. Freezing cold, ice everywhere you can see, its just like your favourite film! Your attire isn't exactly approprite however, and you can't stay here long in just shorts and a t-shirt...");
        
        Room R5 = new Room("MEDERTERANIAN SEA","As you enter this new era, you are instantly met with a roaring wave that knocks you to your knees. Salty sea water splashes into your eyes and temporarily blinds you, as you scramble around the pirate ship to find anything to help you escape the clutches of the storm around you. As you crawl into the ship to find shelter, a one-legged figure ominously stands staring right through your soul. While he does look scary, he might be able to help...");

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

        Item Item0 = new Item("Captains Key","A key that has rusted and smells of the sea. It looks old - thousands of years before your time. Maybe it leads to some sort of pirate ship...",R0,"USED SUCESSFULLY.","key",r0West);
        R2.addItem(Item0);
        r0West.setItem(Item0);
        
        Item Item1 = new Item("Icy Key","This key looks like a sculpted piece of ice. It probably belongs to somewhere cold...",R3,"USED SUCESSFULLY.","key",r3West);
        R1.addItem(Item1);
        r3West.setItem(Item1);
        
        Item Item2 = new Item("Old Boot","A wet, soggy old boot. Nothing special about it. Doesn't seem like it will be of any use...",null,"X","misc",null);
        R3.addItem(Item2);
        
        Npc Boss = new Npc("Captain","Well i've never seen anyone like you in all my days! You've joined us at a bad time you little scallywag - our ships about to gto down! I suggest you use that little time gizmo thing you have.... AND GET OUT WHILE YOU CAN!");
        R5.addNpc(Boss);

        currentRoom = R0;
        player = new Player();
        currentScore = new Score();
        running = true;
        visited.add("LONDON");
    }

    //Map drawing methods
    public String drawMap() {
        return " ".repeat(17) + tag("ICE AGE") + "───" + tag("MEDIEVAL EUROPE") + "............." + "\n"
            + " ".repeat(38) + ":" + " ".repeat(19) + ":" + "\n"
            + " ".repeat(38) + ":" + " ".repeat(19) + ":" + "\n"
            + " ".repeat(12) + tag("MEDERTERANIAN SEA") + "───" + tag("LONDON") + " ".repeat(16) + ":" + "\n"
            + " ".repeat(38) + "│" + " ".repeat(19) + ":" + "\n"
            + " ".repeat(38) + "│" + " ".repeat(19) + ":" + "\n"
            + " ".repeat(32) + tag("ANCIENT EGYPT") + "───" + tag("PREHISTORIC ERA") + "\n"
            + " " + "\n"
            + "Solid lines: Direct links     Partial lines: Non-Adjacant links";
    }

    public String tag(String roomName) {
        for(int i = 0; i < visited.size(); i++) {
            if(visited.get(i).equalsIgnoreCase(roomName)) {
                if(visited.get(i).equalsIgnoreCase(currentRoom.getName())) {
                    return ">" + roomName + "<";
                }
                else {
                    return "[" + roomName + "]";
                }
            }
        }
        String temp = "";
        for(int i = 0; i < roomName.length(); i++) {
            temp = temp + "?";
        }
        return "[" + temp + "]";
    }

    //Other methods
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
        if(!visited.contains(room.getName())) {
            visited.add(room.getName());
        }
    }

    public Player getPlayer() {
        return player;
    }

    public Score getScore() {
        return currentScore;
    }
}
