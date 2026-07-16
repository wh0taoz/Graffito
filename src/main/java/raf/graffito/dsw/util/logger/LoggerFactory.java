package raf.graffito.dsw.util.logger;

public class LoggerFactory {
    private Logger consoleLogger;
    private Logger fileLogger;

    public Logger createLogger(String type){
        if (type == null) return null;

        if (type.equalsIgnoreCase(String.valueOf(LoggerTypes.CONSOLE))) {
            if (consoleLogger == null) {
                consoleLogger = new ConsoleLogger();
            }
            return consoleLogger;
        }
        if (type.equalsIgnoreCase(String.valueOf(LoggerTypes.FILE))) {
            if (fileLogger == null) {
                fileLogger = new FileLogger();
            }
            return fileLogger;
        }

        return null;
    }
}
