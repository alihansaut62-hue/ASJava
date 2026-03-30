//import java.util.Random;
//public class Main {
//    static int number = 0;
//    static boolean WIN = false;
//    public static void main(String[] args) {
//
//        Random rand = new Random();
//
//        int number = rand.nextInt(100_000_0); // число от 0 до 9
//
//
//        Thread thread = new Thread(new Runnable() {
//
//            @Override
//            public void run() {
//                for (int i = 0 ; i <= 200_0000000; i++ ){
//                    Random rand = new Random();
//                    System.out.println(number);
//
//
//
//                    int n = rand.nextInt(100_000_0); // число от 0 до
//                    System.out.println(n);
//                    if (n == number){
//                        System.out.println(n);
//                        WIN = true;
//                        break;
//                    }
//
//                }
//
//            }
//        });
//        Thread thread2 = new Thread(new Runnable() {
//
//            @Override
//            public void run() {
//                for (int i = 0; i <= 100_000; i++){
//                    System.out.println(i);
//                    try {
//                        Thread.sleep(1000);
//                    } catch (InterruptedException e) {
//                        throw new RuntimeException(e);
//                    }
//
//
//                }
//
//            }
//        });
//        thread.start();
//        thread2.start();
//
//    }
//
//}
