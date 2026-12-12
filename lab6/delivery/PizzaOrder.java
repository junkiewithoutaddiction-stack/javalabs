package delivery;

public class PizzaOrder {
    private boolean hasCourier;
    private int pizzasCount;

    public PizzaOrder(boolean hasCourier) {
        this.hasCourier = hasCourier;
        this.pizzasCount = 0;
    }

    // ДЕЛЕГИРОВАНИЕ: говорим throws NoCourierException
    // Тот, кто вызывает метод, ОБЯЗАН обработать эту ошибку
    public void placeOrder(int count) throws NoCourierException {
        
        // 1. Проверка на отрицательное количество (Непроверяемое исключение)
        // Программист должен сам это проверить, компилятор не заставляет
        if (count <= 0) {
            throw new InvalidPizzaCountException("Количество пицц должно быть больше нуля! Вы ввели: " + count);
        }

        // 2. Проверка на курьера (Проверяемое исключение)
        // Если курьера нет, выбрасываем ошибку
        if (!hasCourier) {
            throw new NoCourierException("В вашем районе сейчас нет свободных курьеров. Попробуйте позже.");
        }

        // Если все проверки пройдены — оформляем заказ
        this.pizzasCount = count;
        System.out.println("Заказ оформлен! Пицц в заказе: " + pizzasCount);
    }
}