package obliterated.stuff.utils;

import java.time.LocalDate;

public abstract class DateUtility {
    public static String getMonth() {
        return LocalDate.now().getMonth().name();
    }
}
