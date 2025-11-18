package prova.ex5;

public class LogManager {
    private static volatile LogManager instance;

    private LogManager() {
    }

    public static LogManager getInstance() {
        if (instance == null) {
            synchronized (LogManager.class) {
                if (instance == null) {
                    instance = new LogManager();
                }
            }
        }
        return instance;
    }

    public void logError(String message) {
        System.out.println("[ERRO] " + message);
    }

    public void logEvent(String message) {
        System.out.println("[EVENTO] " + message);
    }

    public void logAudit(String message) {
        System.out.println("[AUDITORIA] " + message);
    }
}
