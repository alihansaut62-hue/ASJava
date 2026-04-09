package java3;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class CarSetTest {

    private CarSet carset;
}

    @Before
    public void setUp() {
        CarSet carset = new CarSet();

        for (int i = 0; i < 100; i++) {
            CarSet.add(new Car("brend" + i, i));
    }
}




    @Before
    public void setUp() {
        carset = new CarHashSet();
        for (int i = 0; i < 100; i++) {
            carset.add(new Car("brend" + i, i));
        }
    }

    @Test
    public void size() {
        assertEquals(100, carset.size());
    }
}