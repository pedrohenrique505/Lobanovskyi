package br.com.footballmanager;

// We need to import ArrayList and List to use dynamic collections.
// A List is an interface, and ArrayList is the implementation we will use.
import java.util.ArrayList;
import java.util.List;

/**
 * The Team class represents a football team, which will hold multiple Player objects.
 * This demonstrates the concept of "Composition" in OOP (a Team "has" Players).
 */
public class Team {

    private String name;
    
    // A 'List' can grow and shrink dynamically, unlike standard arrays.
    // We specify <Player> to ensure this list only contains Player objects.
    private List<Player> roster;

    /**
     * The Constructor initializes the team's name and prepares an empty list for the roster.
     */
    public Team(String name) {
        this.name = name;
        // The 'new ArrayList<>()' creates the actual list object in memory so we can start adding items.
        this.roster = new ArrayList<>();
    }

    /**
     * This method allows us to add a Player object into our roster List.
     */
    public void addPlayer(Player player) {
        this.roster.add(player);
    }

    /**
     * Iterates through the list of players and displays their information.
     */
    public void listRoster() {
        System.out.println("=========================================");
        System.out.println("Team Roster: " + this.name);
        System.out.println("=========================================");
        
        // This is a "for-each" loop. It goes through every 'Player' element inside the 'roster' list.
        for (Player player : roster) {
            // We call the method we created inside the Player class to show the info!
            player.displayInfo();
        }
        System.out.println("=========================================");
    }

    // Getter and Setter for the team name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
