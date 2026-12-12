package util;

import java.util.Locale;

public final class MoneyFormat {
    private MoneyFormat(){
    }

    public static String format(double amount){
        return String.format(Locale.US, "%,.0f", amount) + " VND";
    }
}
