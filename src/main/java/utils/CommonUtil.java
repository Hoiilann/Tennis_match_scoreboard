package utils;

public class CommonUtil {

    public static int setPage (String page) {
        if (page == null || Integer.parseInt(page)<1) {
            return 1;
        } else {
            return Integer.parseInt(page);
        }
    }
}
