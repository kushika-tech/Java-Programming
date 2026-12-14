public class SingletonLogger {
    private static SingletonLogger instance;
    private SingletonLogger() {}
    public static SingletonLogger getInstance() {
        if (instance == null) instance = new SingletonLogger();
        return instance;
    }
    public void log(String msg) { System.out.println("[LOG] " + msg); }
    public static void main(String[] args) {
        SingletonLogger.getInstance().log("Singleton initialized");
    }
}
