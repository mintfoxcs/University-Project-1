package org.uob.a1;
import java.util.Scanner;
import org.uob.a1.parser.Parser;
import org.uob.a1.gameobjects.Map;

public class Main {

    public static void main(String[] args) {
        Scanner inputDevice = new Scanner(System.in);
        Map map = new Map();
        Parser parser = new Parser();
        while(map.isRunning()) {
            System.out.println("PLEASE ENTER A COMMAND:");
            String input = inputDevice.nextLine();
            System.out.println(parser.parse(map, input));
            
        } 
    }
}
