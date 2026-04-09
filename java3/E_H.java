package java3;
public class E_H {
    public static void main(String[] args){
        Car car = new Car("bmw",4);
        Car car2 = new Car("bmw",4);
        System.out.println("equals");
        System.out.println(car.equals(car2));
        System.out.println("просто ==");
        System.out.println(car == car2);


    }

}
