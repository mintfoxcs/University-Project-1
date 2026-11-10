package org.uob.a1.parser;
import org.uob.a1.gameobjects.Map;
import org.uob.a1.gameobjects.Item;
import org.uob.a1.gameobjects.Exit;
import org.uob.a1.gameobjects.Npc;

public class Parser {

    public Parser() {}

    //Main parse method
    public String parse(Map map, String input) {
        input = input.toLowerCase();
        input = input.trim();
        String[] parts = input.split(" ",2);
        switch (parts[0]) {
            
            //Commands with 1 word
            
            case "quit":
            case "exit":
                map.setRunning(false);
                return "SHUTTING DOWN.";
            
            case "help":
                return "STATEMENTS:" + "\n" + "quit/exit - exits the game." + "\n" + "move <direction> - moves the player in any direction of your choosing." + "\n" + "look - see display information of a room/item." + "\n" + "take/get - grab an item if available." + "\n" + "use/activate <item> - use an item in your inventory." + "\n" + "talk/talk to <npc> - chat to an NPC if you are in the same room." + "\n" + "score - check your current score." + "\n" + "inventory - see the contents of your inventory." + "\n" + "map - View a map of the realms you have visited/are yet to visit.";
            
            case "score":
                return "SCORE: " + map.getScore().getScore();
            
            case "inventory":
                return map.getPlayer().getInventory();

            case "map":
                return map.drawMap();
            
            //Commands with 2 words
            
            case "look":
                if(parts.length == 1) {
                    return map.getCurrentRoom().toString();
                }
                else {
                    Item found = map.getCurrentRoom().getItem(parts[1]);
                    if(found == null) {
                        return "ITEM NOT FOUND.";
                    }
                    else {
                        return "ITEM: " + found.getDescription();
                    }
                }
            
            case "take":
            case "get":
                if(parts.length == 1) {
                    return "SPECIFY THE ITEM YOU WANT TO TAKE.";
                }
                else {
                    Item found = map.getCurrentRoom().getItem(parts[1]);
                    if(found == null) {
                        return "NO ITEM TO TAKE.";
                    }
                    else {
                        map.getPlayer().addItem(found);
                        map.getCurrentRoom().removeItem(found);
                        return "SUCCESS. " + found.getName().toUpperCase() + " ADDED.";
                    }
                }

            case "use":
            case "activate":
                if(parts.length == 1) {
                    return "UNABLE TO USE.";
                }
                
                Item found = map.getPlayer().getItem(parts[1]);
                if(found == null) {
                    return "ITEM NOT IN INVENTORY.";
                }

                if(found.getUsedIn() != map.getCurrentRoom()) {
                    return "WRONG ROOM.";
                }

                if(found.getType().equalsIgnoreCase("key")) {
                    Exit door = (Exit) found.getTarget();
                    if(!door.getLocked()) {
                        return "ITEM ALREADY USED.";    
                        }
                    else {
                        door.setLocked(false);
                        map.getScore().unlock();
                        return "ITEM USED: " + found.getUsedText();
                    }
                }

            case "talk":
                if(parts.length == 1) {
                    return "PLEASE SPECIFY THE NPC YOU WANT TO TALK TO. (e.g. 'Talk to wizard')";
                }
                String answer = parts[1];
                String result = "";
                if(answer.startsWith("to ")) {
                    answer = answer.substring(3);
                }
                Npc found2 = map.getCurrentRoom().getNpc(answer);
                if(found2 == null) {
                    result = "NPC NOT FOUND.";
                }
                else {
                    result = found2.getDialogue();
                }
                return result;

            case "move":
                if(parts.length == 1) {
                    return "PLEASE SPECIFY THE DIRECTION YOU WANT TO MOVE IN.";
                }
                String movement = parts[1];
                Exit exit2 = map.getCurrentRoom().getExit(movement);
                if(exit2 == null) {
                    return "NOT A VALID EXIT.";
                }
                if(exit2.getLocked()) {
                    return "EXIT IS LOCKED. USE/FIND THE RELEVANT KEY.";
                }
                else {
                    map.setCurrentRoom(exit2.getDestination());
                    map.getScore().move();
                    return "MOVED INTO " + map.getCurrentRoom().toString();
                }
            
            default:
                return "INVALID INPUT. TRY AGAIN";
        }
    }
}
