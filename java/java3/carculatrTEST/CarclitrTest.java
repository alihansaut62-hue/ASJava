package java3.carculatr;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CarclitrTest {

    private Carclitr carclitr;

    @Before
    public void setUp() {
        carclitr = new Carclitr();
    }

    @Test
    public void add() {
        int result = carclitr.add(5,5);
        assertEquals(10, result);
    }


    @Test
    public void div() {
        int result = (int) carclitr.div(20, 5);
        assertEquals(4, result);


    }
}