package main;

import delivery.PizzaOrder;
import delivery.NoCourierException;
import delivery.InvalidPizzaCountException;

public class Main {
    private static final int PIZZAS_TWO = 2;
    private static final int PIZZAS_INVALID = -5;
    private static final int PIZZAS_THREE = 3;

    public static void main(String[] args) {
        
        // Нет курьера (Проверяемое исключение)
        System.out.println("--- Тест 1: Нет курьера ---");
        PizzaOrder order1 = new PizzaOrder(false); // Курьера нет
        try {
            order1.placeOrder(PIZZAS_TWO);
        } catch (NoCourierException e) {
            System.out.println("Ошибка доставки: " + e.getMessage());
        }

        // Ввели отрицательное число (Непроверяемое исключение)
        System.out.println("\n--- Тест 2: Неверное количество ---");
        PizzaOrder order2 = new PizzaOrder(true); // Курьер есть
        try {
            order2.placeOrder(PIZZAS_INVALID);
        } catch (InvalidPizzaCountException e) {
            System.out.println("Ошибка ввода: " + e.getMessage());
        } catch (NoCourierException e) {
            System.out.println("Ошибка доставки: " + e.getMessage());
        }

        // Успешный заказ
        System.out.println("\n--- Тест 3: Успех ---");
        PizzaOrder order3 = new PizzaOrder(true);
        try {
            order3.placeOrder(PIZZAS_THREE);
        } catch (NoCourierException e) {
            System.out.println("Ошибка доставки: " + e.getMessage());
        }
    }
}