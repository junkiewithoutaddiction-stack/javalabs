package main;

import the_newest_scrolls.CharClass;

public class Main {
    public static void main(String[] args) {
        System.out.println("Warrior: " + CharClass.WARRIOR.getinfo());
        System.out.println("Is Mage a magic class? " + CharClass.MAGE.isMagic());
        System.out.println("Is Rogue a magic class? " + CharClass.ROGUE.isMagic());

        CharClass[] all = CharClass.values();
        for (int i = 0; i < all.length; i++) {
            System.out.println(all[i].getinfo());
        }

        for (int i = 0; i < all.length; i++) {
            System.out.println("name() = " + all[i].name() + ", ordinal() = " + all[i].ordinal());
        }

        CharClass selected = CharClass.valueOf("MAGE");
        System.out.println("Selected class: " + selected.getinfo());

        CharClass a = CharClass.WARRIOR;
        CharClass b = CharClass.valueOf("WARRIOR");
        System.out.println("a == b ? " + (a == b));           
        System.out.println("a.equals(b) ? " + a.equals(b));   

        try {
            CharClass.valueOf("BOMBARDIER");
        } catch (IllegalArgumentException e) {
            System.out.println("No such class. Play another game.");
        }
    }
}