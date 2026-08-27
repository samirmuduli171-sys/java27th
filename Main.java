public class Main {
    public static void main(String[] args) {
        int n = 5;
        int pos = 2;
        int Bitmask = 1<< pos;

        if((Bitmask & n) == 0){
            System.out.println("Bit is zero");
        } else{
            System.out.println("Bit is one");
        }
    }
}