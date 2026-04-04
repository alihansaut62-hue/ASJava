package java3;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class CarlaistTest {

    private Carlaist carlaist;

    @Before
    public void setUp() {
        carlaist = new CarArrayList();

        for (int i = 0; i < 100; i++) {
            carlaist.add(new Car("brend" + i, i));
        }
    }

    @Test
    public void el100() {
        assertEquals(100, carlaist.size());
    }

    @Test
    public void delEl100() {
        assertTrue(carlaist.removeAt(55));
        assertEquals(99, carlaist.size());
    }

    @Test
    public void addAndRemoveCar() {
        Car car = new Car("Toyota", 15);
        carlaist.add(car);
        assertEquals(101, carlaist.size());
        assertTrue(carlaist.remove(car));
        assertEquals(100, carlaist.size());
    }

    @Test
    public void removeNonExistentCar() {
        Car car = new Car("Toyota", 15);
        assertFalse(carlaist.remove(car));
        assertEquals(100, carlaist.size());
    }

    @Test
    public void clearList() {
        carlaist.clear();
        assertEquals(0, carlaist.size());
    }

    @Test
    public void inserIntoMiddle(){
        Car car = new Car("BMW", 1);
        carlaist.add(car, 50);
        Car carfromlist = carlaist.get(50);
        assertEquals("BMW", carfromlist.getBrend());
    }
    @Test
    public void inserIntoFirstPosition(){
        Car car = new Car("BMW", 1);
        carlaist.add(car, 0);
        Car carfromlist = carlaist.get(0);
        assertEquals("BMW", carfromlist.getBrend());
    }
    @Test
    public void inserIntolastPasition(){
        Car car = new Car("BMW", 1);
        carlaist.add(car, 100);
        Car carfromlist = carlaist.get(100);
        assertEquals("BMW", carfromlist.getBrend());
    }

}
