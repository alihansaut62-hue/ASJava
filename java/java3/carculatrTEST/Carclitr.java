package java3.carculatr;

public class Carclitr {

        public int add(String a, String b){
            int num = Integer.parseInt(a);
            int num1 = Integer.parseInt(b);

            return num + num1;
    }

        public int add(int a, int b){
            return a + b;
        }

        public int sub(int a, int b){
            return a - b;
        }

        public int mul(int a, int b){
            return a * b;
        }

        public double div(double a, double b){
            return a / b;
        }


}
