package AbstractComponents;

import java.util.Map;

public class SessionContext {
    private static Map<String, String> localStorageData;
    private static boolean isSnapshotCaptured = false;

    public static synchronized void saveSession(Map<String, String> localStorage) {
        localStorageData = localStorage;
        isSnapshotCaptured = true;
    }

    public static synchronized Map<String, String> getLocalStorage() {
        return localStorageData;
    }

    public static synchronized boolean isCaptured() {
        return isSnapshotCaptured;
    }
}