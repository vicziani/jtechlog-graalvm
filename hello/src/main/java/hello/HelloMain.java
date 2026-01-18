package hello;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class HelloMain {

    public static void main(String[] args) throws Exception {
        System.out.println(new HelloMain().sayHello());
        System.out.println(new HelloMain().readFile());
    }

    public String sayHello() throws Exception {
        var clazz = Class.forName(new StringBuilder("ecivreSolleH.olleh").reverse().toString());
        var instance = clazz.getDeclaredConstructor().newInstance();
        return clazz.getMethod("sayHello").invoke(instance).toString();
    }

    public String readFile() throws IOException {
        try (var reader = new BufferedReader(new InputStreamReader(HelloMain.class.getResourceAsStream(new StringBuilder("txt.olleh/").reverse().toString())))) {
            return reader.readLine();
        }
    }
}
