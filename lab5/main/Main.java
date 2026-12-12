package main;

import mobile.TariffPlan;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("Тарифы до 500 руб:");
        TariffPlan[] cheapPlans = TariffPlan.findCheapTariffs(500);
        
        for (TariffPlan plan : cheapPlans) {
            System.out.println(plan.getDetails());
        }

        TariffPlan b = TariffPlan.valueOf("BASIC");
        System.out.println("a == b ? " + (TariffPlan.BASIC == b));           
        System.out.println("a.equals(b) ? " + TariffPlan.BASIC.equals(b));   
    }
}