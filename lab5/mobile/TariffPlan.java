package mobile;

import java.util.ArrayList;
import java.util.List;

public enum TariffPlan {
    BASIC("Basic", 300, 5, false),
    STANDARD("Standard", 600, 20, false),
    PREMIUM("Premium", 1200, 50, true);

    private final String planName;
    private final int price;
    private final int gigabytes;
    private final boolean unlimitedCalls;

    TariffPlan(String planName, int price, int gigabytes, boolean unlimitedCalls) {
        this.planName = planName;
        this.price = price;
        this.gigabytes = gigabytes;
        this.unlimitedCalls = unlimitedCalls;
    }

    public int getPrice() {
        return price;
    }

    public String getDetails() {
        final String FORMAT = "Tariff: %s | Price: %d RUB | Data: %d GB | Unlimited Calls: %b";
        return String.format(FORMAT, planName, price, gigabytes, unlimitedCalls);
    }

    public static TariffPlan[] findCheapTariffs(int maxPrice) {
        List<TariffPlan> resultList = new ArrayList<>();
        
        for (TariffPlan c : TariffPlan.values()) {
            if (c.getPrice() <= maxPrice) {
                resultList.add(c);
            }
        }
        
        return resultList.toArray(new TariffPlan[0]);
    }
}