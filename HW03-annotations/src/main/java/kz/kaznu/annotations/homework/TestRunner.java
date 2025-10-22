package kz.kaznu.annotations.homework;

import java.lang.reflect.*;
import java.util.*;

public class TestRunner {
    private static List<Method> getAnnotatedMethods(
            Class<?> cls, Class<? extends java.lang.annotation.Annotation> annotation) {
        List<Method> methods = new ArrayList<>();
        for (Method m : cls.getDeclaredMethods()) {
            if (m.isAnnotationPresent(annotation)) {
                m.setAccessible(true);
                methods.add(m);
            }
        }
        return methods;
    }

    public static void run(String className) {
        try {
            Class<?> testClass = Class.forName(className);

            List<Method> beforeMethods = getAnnotatedMethods(testClass, Before.class);
            List<Method> afterMethods = getAnnotatedMethods(testClass, After.class);
            List<Method> testMethods = getAnnotatedMethods(testClass, Test.class);

            int passed = 0;
            int failed = 0;

            for (Method test : testMethods) {
                Object instance = testClass.getDeclaredConstructor().newInstance();

                try {
                    // Before
                    for (Method before : beforeMethods) before.invoke(instance);

                    // Test
                    test.invoke(instance);
                    passed++;

                } catch (InvocationTargetException e) {
                    failed++;
                    System.out.println("❌ " + test.getName() + " failed: " + e.getCause());

                } catch (Exception e) {
                    failed++;
                    System.out.println("❌ " + test.getName() + " failed: " + e);

                } finally {
                    // After
                    for (Method after : afterMethods) after.invoke(instance);
                }
            }

            System.out.println("\n--- TEST SUMMARY ---");
            System.out.println("Total: " + testMethods.size());
            System.out.println("Passed: " + passed);
            System.out.println("Failed: " + failed);

        } catch (Exception e) {
            System.out.println("Framework error: " + e);
        }
    }
}
