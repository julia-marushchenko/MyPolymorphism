/**
 *  Java program to demonstrate polymorphism.
 */

package com.collections;

import java.util.ArrayList;
import java.util.List;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program
    public static void main(String[] args) {

        // Creating different instances with type Monster.
        Monster monster = new Vampire("Stephan");
        Monster monster1 = new Warewolf("Jack");
        Monster monster2 = new Zombie("Fly");
        Vampire vampire = new Vampire("Jean");

        // Creating a collection to store instances of Monster
        List<Monster> house = new ArrayList<>();

        // Adding elements to the list named 'house'
        house.add(monster);
        house.add(monster1);
        house.add(monster2);
        house.add(vampire);

        // Printing the list to console.
        System.out.println(house);

    }
}

class Monster {

    String name;

    public Monster(String name) {
        this.name = name;
    }

    public void attack(){

        System.out.println("Parent Attack method.");

    }

    @Override
    public String toString() {
        return "Monster{" +
                "name='" + name + '\'' +
                '}';
    }
}

class Vampire extends Monster {

    public Vampire(String name) {
        super(name);
    }

    @Override
    public String toString() {
        return "Vampire{" +
                "name='" + name + '\'' +
                '}';
    }

}

class Warewolf extends Monster {

    public Warewolf(String name) {
        super(name);
    }

    @Override
    public String toString() {
        return "Warewolf{" +
                "name='" + name + '\'' +
                '}';
    }
}

class Zombie extends Monster {

    public Zombie(String name) {
        super(name);
    }

    @Override
    public String toString() {
        return "Zombie{" +
                "name='" + name + '\'' +
                '}';
    }
}