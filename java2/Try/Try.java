package Try;

public class Try {
    public static void main(String[] args) {
    int[] arr = {1, 2, 3};
    try {


    System.out.println(arr[5]);}
    catch (ArrayIndexOutOfBoundsException e){
        System.out.println("далбаеь");   }
    try {
        System.out.println(0 / 0);

        System.out.println("yjhvbc");
        System.out.println(0 / 0);
    }catch (Exception s){
         System.out.println("Ошибка");
        }
}

}
