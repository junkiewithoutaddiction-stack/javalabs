package main;

import mobile.TariffPlan;

public class Main {
    public static void main(String[] args) {
        // 1. Прямое обращение к конкретному тарифу
        System.out.println("Basic plan: " + TariffPlan.BASIC.getDetails());

        // 2. Проверка логического поля через геттер
        System.out.println("Is Premium unlimited? " + TariffPlan.PREMIUM.isUnlimitedCalls());
        System.out.println("Is Standard unlimited? " + TariffPlan.STANDARD.isUnlimitedCalls());

        // 3. Встроенный метод values() - получаем массив всех тарифов
        TariffPlan[] allPlans = TariffPlan.values();
        
        // 4. Цикл for для вывода всех тарифов
        for (int i = 0; i < allPlans.length; i++) {
            System.out.println(allPlans[i].getDetails());
        }

        // 5. Встроенные методы name() и ordinal()
        for (int i = 0; i < allPlans.length; i++) {
            System.out.println("name() = " + allPlans[i].name() + ", ordinal() = " + allPlans[i].ordinal());
        }

        // 6. Встроенный метод valueOf() - поиск по строке
        TariffPlan selected = TariffPlan.valueOf("PREMIUM");
        System.out.println("Selected plan: " + selected.getDetails());

        // 7. Сравнение через == и equals()
        TariffPlan a = TariffPlan.BASIC;
        TariffPlan b = TariffPlan.valueOf("BASIC");
        System.out.println("a == b ? " + (a == b));           
        System.out.println("a.equals(b) ? " + a.equals(b));   
    }
}