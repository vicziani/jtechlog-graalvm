package hello;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HelloMainTest {

    @Test
    void sayHello() throws Exception {
        var result = new HelloMain().sayHello();
        assertEquals("Hello World!", result);
    }

    @Test
    void readFile() throws Exception {
        var result = new HelloMain().readFile();
        assertEquals("Hello World!", result);
    }
}
