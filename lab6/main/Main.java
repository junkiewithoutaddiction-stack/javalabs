package main;

import delivery.PizzaOrder;
import delivery.NoCourierException;
import delivery.InvalidPizzaCountException;

public class Main {
    private static final int PIZZAS = 1;
    private static final int PIZZASS = 1;
    private static final int PEOPLE = 0;

    public static void main(String[] args) {

        System.out.println("--- Тест 1: Только обрабатываемое исключение ---");
        PizzaOrder order1 = new PizzaOrder(false);
        try {
            order1.placeOrder(PIZZAS);
        } catch (NoCourierException e) {
            System.out.println("Ошибка доставки: " + e.getMessage());
        }

        System.out.println("\n--- Тест 2: Ловим все exception ---");
        PizzaOrder order2 = new PizzaOrder(true);
        try {
            order2.placeOrder(PIZZASS);
            int perPerson = order2.pizzasPerPerson(PEOPLE);
            System.out.println("Пицц на человека: " + perPerson);
        } catch (Exception e) {
            System.out.println("Перехвачено исключение: " + e.getClass().getSimpleName() + " : " + e.getMessage());
        }
    }
}