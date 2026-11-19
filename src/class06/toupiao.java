package class06;

import java.util.Random;

public class toupiao {
    public static void main(String[] args) {
        int [] arr = new int[6];
        Random r = new Random();
        for (int i=0; i<1000; i++){
            int num = r.nextInt(0, 6);
            arr[num]++;
        }
        // 统计得票数
        for(int i=0; i<arr.length;i++){
            if (i==0){
                System.out.println("弃票人数有" + arr[i] + "人");
            } else {
                System.out.println("第" + i + "人得票数是" + arr[i] + "票");
            }
        }
    }
}
