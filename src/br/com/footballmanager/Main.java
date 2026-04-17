package br.com.footballmanager;

/**
 * This is the entry point for our Java application. 
 * Every standalone Java program needs a 'main' class to start execution.
 */
public class Main {

    /**
     * Detailed breakdown of the main method signature:
     * - public: Accessible from anywhere. The Java runtime needs this to execute it.
     * - static: Belongs to the class itself, meaning we don't need to create an object of Main to run it.
     * - void: It doesn't return any value upon finishing.
     * - main: The specific name the Java Virtual Machine (JVM) looks for.
     * - String[] args: Allows us to pass command-line arguments when starting the program (not used here).
     */
    public static void main(String[] args) {
        
        // 1. We create a 'Team' object by using the 'new' keyword and calling the constructor.
        Team myTeam = new Team("Dream Team FC");

        // 2. We create 'Player' objects, passing the attributes required by the Player constructor.
        Player player1 = new Player("Lionel Messi", "Forward", 99);
        Player player2 = new Player("Kevin De Bruyne", "Midfielder", 95);
        Player player3 = new Player("Virgil van Dijk", "Defender", 93);

        // 3. We use the 'addPlayer' method from our Team class to add the players dynamically.
        myTeam.addPlayer(player1);
        myTeam.addPlayer(player2);
        myTeam.addPlayer(player3);

        // 4. Finally, we tell the team to list all its players!
        myTeam.listRoster();
    }
}
