package java3;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class CarlaistTest {

    private Carlaist carlaist;

    @Before
    public void setUp() {
        carlaist = new Carlaist() {
            private final List<Car> cars = new ArrayList<>();

            @Override
            public Car get(int index) {
                return cars.get(index);
            }

            @Override
            public void add(Car car) {
                cars.add(car);
            }

            @Override
            public void add(Car car, int index) {

            }

            @Override
            public boolean remove(Car car) {
                return cars.remove(car);
            }

            @Override
            public boolean removeAt(int index) {
                if (index < 0 || index >= cars.size()) {
                    return false;
                }
                cars.remove(index);
                return true;
            }

            @Override
            public int size() {
                return cars.size();
            }

            @Override
            public void clear() {
                cars.clear();
            }
        };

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
}
