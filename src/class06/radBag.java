package class06;

import java.util.Random;

public class radBag {
    public static void main(String[] args) {
        double M = 100;
        int N = 10;
        double[] arr = arrMoney(M,N);
        for (int i=0; i<arr.length;i++){
            System.out.printf("%.2f ", arr[i]);
        }
        System.out.println();
    }
    public static double[] arrMoney(double total, int count){
        double[] money = new double[count];
        double used = 0;
        Random random = new Random();
        for(int i=0; i<count-1; i++){
            double max = total - used - 0.1 * (count - 1 - i);
            money[i] = 0.1 + random.nextDouble(max - 0.1);
            used += money[i];
        }
        money[count-1] = total - used;
        return  money;
    }
}
