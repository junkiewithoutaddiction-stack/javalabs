package fantasy;

public class Elf extends Creature {
    private int age;

    // Теперь конструктор Эльфа требует оружие, чтобы передать его родителю
    public Elf(String name, int age, String weapon) {
        super(name, weapon); // <--- ПЕРЕДАЕМ ИМЯ И ОРУЖИЕ РОДИТЕЛЮ
        this.age = age;
    }

    @Override
    public void performAction() {
        // Используем оружие, которое лежит в родительском классе
        System.out.println("Elf " + name + " is shooting from " + this.weapon);
    }

    @Override
    public void showInfo() {
        super.showInfo(); // Родитель выведет имя и оружие
        System.out.println("Age: " + this.age); // А мы добавим возраст
    }
}