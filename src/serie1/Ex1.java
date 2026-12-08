package serie1;

public class Ex1 {
    public static void main(String[] args) {
    	
        byte b = 10;
        short p = 20;
        int n = 100;
        long q = 500L;
        float x = 0.0f;
        double y = 0.0;
        
        b = (byte) n;
        b = 25;
        x = 2 * q;
        y = b * b;
        p = (short) (b * b);
        b = (byte) (b + 5);
        x = 2.5f;
        x = (float) 2.5;
        y = 2.5f;
        y = 2.5;
        
        System.out.println("Resultats finaux : b = " + b + ", p = " + p + ", n = " + n + ", q = " + q + ", x = " + x + ", y = " + y);
    }
}