package java3;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class CarlaistTest {

    private Carlaist carlaist;

    @Before
    public void setUp() throws Exception {

    }

    @Test
    public void el100 (){
        for (int i = 0;i <100; i++ ){
            carlaist.add(new Car("brend" + i, i ));
        }
        assertEquals(100,carlaist.size());
    }
//    @Test
}