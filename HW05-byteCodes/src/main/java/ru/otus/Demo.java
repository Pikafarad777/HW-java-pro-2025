package ru.otus;

public class Demo {
    public static void main(String[] args) {
        TestLoggingInterface test = LoggingProxy.create();
        test.calculation(6);
        test.calculation(1, 2);
        test.calculation(3, 4, "hello");
    }
}
