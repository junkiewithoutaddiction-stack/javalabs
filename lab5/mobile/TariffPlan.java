package mobile;

public enum TariffPlan {
    // Список тарифов: Название, Цена (руб), Гигабайты, Безлимитные минуты? (да/нет)
    BASIC("Basic", 300, 5, false),
    STANDARD("Standard", 600, 20, false),
    PREMIUM("Premium", 1200, 50, true);

    // Поля (характеристики тарифа). final = нельзя изменить после создания.
    private final String planName;
    private final int price;
    private final int gigabytes;
    private final boolean unlimitedCalls;

    // Приватный конструктор. Вызывается автоматически при объявлении тарифов выше.
    TariffPlan(String planName, int price, int gigabytes, boolean unlimitedCalls) {
        this.planName = planName;
        this.price = price;
        this.gigabytes = gigabytes;
        this.unlimitedCalls = unlimitedCalls;
    }

    // Геттер, чтобы узнать, безлимитные ли звонки
    public boolean isUnlimitedCalls() {
        return unlimitedCalls;
    }

    // Метод, который возвращает красивую строку с информацией
    public String getDetails() {
        final String FORMAT = "Tariff: %s | Price: %d RUB | Data: %d GB | Unlimited Calls: %b";
        return String.format(FORMAT, planName, price, gigabytes, unlimitedCalls);
    }
}