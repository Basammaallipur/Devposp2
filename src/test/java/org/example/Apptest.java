package org.example;
import org.App;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Apptest {
    @Test
    public void testAdd(){
        App app = new App();
        int result = app.add(2, 3);
        System.out.println("Running test: 2 + 3= " +result);
        assertEquals(5,result);
    }
}
