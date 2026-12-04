package fantasy;

public abstract class Creature implements Action {
    protected String name;
    protected String weapon; // <--- ДОБАВИЛИ ПОЛЕ ОРУЖИЯ

    // В конструктор тоже добавили оружие
    public Creature(String name, String weapon) {
        this.name = name;
        this.weapon = weapon;
    }

    public void showInfo() {
        System.out.println("Creature name: " + this.name);
        System.out.println("Weapon: " + this.weapon); // <--- ВЫВОДИМ ОРУЖИЕ ЗДЕСЬ
    }

    public abstract void performAction();
}