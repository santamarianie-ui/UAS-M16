public class LoggerSingleton {

    // Satu-satunya instance
    private static LoggerSingleton instance;

    // Private Constructor
    private LoggerSingleton() {
    }

    // Mengambil instance
    public static synchronized LoggerSingleton getInstance() {
        if (instance == null) {
            instance = new LoggerSingleton();
        }
        return instance;
    }

    // Method mencatat log
    public void catat(String event) {
        System.out.println("LOG SERVER: " + event);
    }
}