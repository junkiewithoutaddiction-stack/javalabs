package fantasy;

public class Orc extends Creature {
    // У Орка больше нет своего поля weapon, оно унаследовано

    public Orc(String name, String weapon) {
        super(name, weapon); // <--- ПЕРЕДАЕМ ИМЯ И ОРУЖИЕ РОДИТЕЛЮ
    }

    @Override
    public void performAction() {
        System.out.println("Orc " + name + " is swinging a " + this.weapon);
    }

    // Метод showInfo можно вообще удалить!
    // Нас устроит родительский, так как он выводит и имя, и оружие.
}