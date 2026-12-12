package gr.aueb.cf;

public class Math {

    public static void main(String[] args) {

        int num1 = 0;
        int num2 = 0;
        int result = 0;
    }

    public static int sum(int a, int b){
        return a + b;
    }

    public static int div(int a, int b){
        if (b == 0) return 0;
        return a / b;
    }

    public static int sub(int a, int b){
        return a - b;
    }
}
