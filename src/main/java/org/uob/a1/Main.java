package org.uob.a1;
import java.util.Scanner;
import org.uob.a1.parser.Parser;
import org.uob.a1.gameobjects.Map;

public class Main {

    public static void main(String[] args) {
        //Creating input device, map and parser
        Scanner inputDevice = new Scanner(System.in);
        Map map = new Map();
        Parser parser = new Parser();
        
        //Intro Text
        System.out.println("Your name is Ewan Power. Currently in the year 4019, you decide to use all of your training and take a shot at earning the ability to time travel. To access this, you must complete a test to prove you are worthy of wielding the time-travel talisman. One chance. One shot at your dream. During your test, your arch nemesis sabotages you! You find yourself spiralling through hundreds of thousands of time periods. When you finally stop falling through time, you have no clue where you are or how to get home. With your time talisman broken into pieces, you have a limited amount of time to find the pieces scattered across the universe and get yourself back home, before you and the talisman are lost in time FOREVER. Will you navigate through millions of years successfully? Or will you crumble under the pressure...");
        System.out.println("");
        System.out.println("STATEMENTS:" + "\n" + "quit/exit - exits the game." + "\n" + "move <direction> - moves the player in any direction of your choosing." + "\n" + "look - see display information of a room/item." + "\n" + "take/get - grab an item if available." + "\n" + "use/activate <item> - use an item in your inventory." + "\n" + "talk/talk to <npc> - chat to an NPC if you are in the same room." + "\n" + "score - check your current score." + "\n" + "inventory - see the contents of your inventory." + "\n" + "map - View a map of the realms you have visited/are yet to visit.");

        //Main loop
        while(map.isRunning()) {
            System.out.println("");
            System.out.println("PLEASE ENTER A COMMAND:");
            String input = inputDevice.nextLine();
            System.out.println("");
            System.out.println(parser.parse(map, input));
            
        } 
    }
}
