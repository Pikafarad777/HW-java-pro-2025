package kz.kaznu.annotations.homework;

public class MyTests {

    @Before
    public void setup() {
        System.out.println("Before test");
    }

    @Test
    public void testSuccess() {
        System.out.println("Running successful test");
    }

    @Test
    public void testFail() {
        System.out.println("Running failed test");
        throw new RuntimeException("Test failed intentionally");
    }

    @After
    public void tearDown() {
        System.out.println("After test");
    }
}
