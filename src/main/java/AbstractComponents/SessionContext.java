package AbstractComponents;

import org.openqa.selenium.Cookie;
import java.util.Map;
import java.util.Set;

public class SessionContext {
    private static Set<Cookie> sessionCookies;
    private static Map<String, String> localStorageData;
    private static boolean isSnapshotCaptured = false;

    public static synchronized void saveSession(Set<Cookie> cookies, Map<String, String> localStorage) {
        sessionCookies = cookies;
        localStorageData = localStorage;
        isSnapshotCaptured = true;
    }

    public static synchronized Set<Cookie> getCookies() {
        return sessionCookies;
    }

    public static synchronized Map<String, String> getLocalStorage() {
        return localStorageData;
    }

    public static synchronized boolean isCaptured() {
        return isSnapshotCaptured;
    }
}