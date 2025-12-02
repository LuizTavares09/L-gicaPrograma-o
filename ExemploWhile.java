public class ExemploWhile {
    public static void main(String[] args) {
        int x = 0;
        while(x <= 9){
            System.out.println("Paulo! mas com while");
            x++;
        }
        x = 100;
        do{
            System.out.println("Paulo! mas com do while");
        }while(x <= 9);
    }
}