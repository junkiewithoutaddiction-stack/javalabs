package delivery;

public class PizzaOrder {
    private boolean hasCourier;
    private int pizzasCount;

    public PizzaOrder(boolean hasCourier) {
        this.hasCourier = hasCourier;
        this.pizzasCount = 0;
    }

    public void placeOrder(int count) throws NoCourierException {
        if (count <= 0) {
            throw new InvalidPizzaCountException("Количество пицц должно быть больше нуля! Вы ввели: " + count);
        }
        if (!hasCourier) {
            throw new NoCourierException("В вашем районе сейчас нет свободных курьеров. Попробуйте позже.");
        }
        this.pizzasCount = count;
        System.out.println("Заказ оформлен! Пицц в заказе: " + pizzasCount);
    }

    public int pizzasPerPerson(int peopleCount) {
        return this.pizzasCount / peopleCount;
    }
}