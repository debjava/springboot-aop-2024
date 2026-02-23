package com.ddlab.rnd.temp;
public class LoggingDecorator implements Service {
    private final Service decoratedService;

    public LoggingDecorator(Service service) {
        this.decoratedService = service;
    }

    @Override
    public void execute() {
        System.out.println("Logging before execution");
        decoratedService.execute();
        System.out.println("Logging after execution");
    }
}
