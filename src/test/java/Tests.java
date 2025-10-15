import org.example.MainClass;
import org.junit.Test;

import static org.example.MainClass.add;
import static org.junit.Assert.assertEquals;

public class Tests {

    @Test
    public void addTest()
    {
        int x  = add(5,3);
       assertEquals(8, x);
    }


    @Test
    public void subtractTest()
    {
        int x = MainClass.subtract(5,3);
        assertEquals("Test fails", 2, x);

    }




}
