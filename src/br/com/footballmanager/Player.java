package br.com.footballmanager;

/**
 * The Player class represents a football player in our game.
 * We use classes as blueprints to create objects (in this case, individual players).
 */
public class Player {

    // These are the "attributes" or "properties" of the class.
    // They are 'private' to enforce "Encapsulation" - this means they cannot be 
    // changed directly from outside this class, protecting the data.
    private String name;
    private String position;
    private int skillLevel; // Skill level from 0 to 100

    /**
     * This is the "Constructor". It has the exact same name as the class.
     * Its purpose is to initialize a new object when we use the 'new' keyword.
     * We pass the initial values for the attributes here.
     */
    public Player(String name, String position, int skillLevel) {
        this.name = name;
        this.position = position;
        this.skillLevel = skillLevel;
    }

    // --- Getters and Setters ---
    // These methods allow controlled access to our private attributes.
    // A 'getter' returns the value, and a 'setter' updates it.

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public int getSkillLevel() {
        return skillLevel;
    }

    public void setSkillLevel(int skillLevel) {
        // We can even add rules here. For example, ensuring skillLevel is between 0 and 100.
        if (skillLevel >= 0 && skillLevel <= 100) {
            this.skillLevel = skillLevel;
        }
    }

    /**
     * This is a custom "method". Methods represent the "actions" or "behaviors" an object can perform.
     * This specific method will print the player's information to the console.
     */
    public void displayInfo() {
        System.out.println("Player: " + name + " | Position: " + position + " | Skill: " + skillLevel);
    }
}
