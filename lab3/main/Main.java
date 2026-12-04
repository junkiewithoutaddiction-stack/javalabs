package main;

import fantasy.Creature;
import fantasy.Elf;
import fantasy.Orc;

public class Main {
    public static void main(String[] args) {
        // Эльфу добавили лук
        Creature c1 = new Elf("Alleria", 3300, "Bow"); 
        // Орку добавили молот (он уже был, но теперь передается через super)
        Creature c2 = new Orc("Thrall", "Doomhammer");

        c1.showInfo();
        c1.performAction();

        c2.showInfo();
        c2.performAction();
    }
}