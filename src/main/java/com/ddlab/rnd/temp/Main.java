package com.ddlab.rnd.temp;
public class Main {
    public static void main(String[] args) {
        Service realService = new RealService();
        Service loggingService = new LoggingDecorator(realService);

        loggingService.execute();
    }
}
