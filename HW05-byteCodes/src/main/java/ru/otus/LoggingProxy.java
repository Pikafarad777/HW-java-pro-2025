package ru.otus;

import java.lang.reflect.*;

public class LoggingProxy {

    public static TestLoggingInterface create() {
        TestLoggingInterface original = new TestLogging();

        return (TestLoggingInterface) Proxy.newProxyInstance(
                original.getClass().getClassLoader(), original.getClass().getInterfaces(), (proxy, method, args) -> {
                    Method originalMethod = original.getClass().getMethod(method.getName(), method.getParameterTypes());

                    if (originalMethod.isAnnotationPresent(Log.class)) {
                        System.out.print("executed method: " + method.getName());
                        if (args != null && args.length > 0) {
                            System.out.print(", param: ");
                            for (int i = 0; i < args.length; i++) {
                                System.out.print(args[i]);
                                if (i < args.length - 1) System.out.print(", ");
                            }
                        }
                        System.out.println();
                    }
                    return method.invoke(original, args);
                });
    }
}
