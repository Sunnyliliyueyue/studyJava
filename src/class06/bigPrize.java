package class06;

import java.util.Random;
import java.util.Scanner;

public class bigPrize {

    public static void main(String[] args) {
        // 中奖号码 前5个 0-36要求不重复 后两个 0-12要求不重复 但是可以和前面的重复
        int[] prizeNumber = getPrize();
        // 打印中奖号码
        System.out.print("中奖号码为：");
        printPrize(prizeNumber);

        // 购买者数字
        int[] buyerNumber = getBuyerNumber();
        System.out.print("购买者数字为：");
        printPrize(buyerNumber);

        // 是否中奖，中几等奖
        checkPrize(prizeNumber, buyerNumber);
    }
    public static int[] getPrize() {
        Random random = new Random();
        int[] prizeNumber = new int[7];
        for (int i=0; i<5;){
            int number1 = random.nextInt(0, 37);
            // 只和已经抽到的数字比较，未填的位置是0，不能让0被当成重复
            boolean flag = isDuplicate(prizeNumber, number1, 0, i);
            if (!flag){
                prizeNumber[i] = number1;
                i++;
            }
        }
        for(int i=0; i<2;){
            int number2 = random.nextInt(0, 13);
            boolean flag = isDuplicate(prizeNumber, number2, 5, 5 + i);
            if (!flag){
                prizeNumber[i+5] = number2;
                i++;
            }
        }
        return prizeNumber;
    }
    public static boolean isDuplicate(int[] array, int number, int start, int end){
        for (int i=start; i<end; i++){
            if (array[i] == number){
                return true;
            }
        }
        return false;
    }

    public static int[] getBuyerNumber() {
        int[] buyerNumber = new int[7];
        Scanner scanner = new Scanner(System.in);
        for (int i=0; i<5; i++) {
            // 一个数字没验通过就重新输入，不要多读一次输入
            while (true) {
                System.out.println("请输入第" + (i+1) + "个数字：");
                int number2 = scanner.nextInt();
                if (number2 < 0 || number2 > 36){
                    System.out.println("输入数字超出范围，请重新输入");
                    continue;
                }
                // 只和已经输入的数字比较，未填的位置是0，不能让0被当成重复
                if (isDuplicate(buyerNumber, number2, 0, i)) {
                    System.out.println("输入数字重复，请重新输入");
                    continue;
                }
                buyerNumber[i] = number2;
                break;
            }
        }
        for (int i=0; i<2; i++) {
            // 后两位只在它们之间不重复，可以和前面的重复
            while (true) {
                System.out.println("请输入第" + (i+6) + "个数字：");
                int number2 = scanner.nextInt();
                if (number2 < 0 || number2 > 12){
                    System.out.println("输入数字超出范围，请重新输入");
                    continue;
                }
                if (isDuplicate(buyerNumber, number2, 5, 5 + i)) {
                    System.out.println("输入数字重复，请重新输入");
                    continue;
                }
                buyerNumber[i+5] = number2;
                break;
            }
        }
        return buyerNumber;
    }

    public static void checkPrize(int[] prizeNumber, int[] buyerNumber) {
        int count1 = 0;
        int count2 = 0;
        for (int i=0; i<5; i++){
            for (int j=0; j<5; j++){
                if (prizeNumber[i] == buyerNumber[j]){
                    count1++;
                }
            }
        }

        for (int i=5; i<7; i++){
            for (int j=5; j<7; j++){
                if (prizeNumber[i] == buyerNumber[j]){
                    count2++;
                }
            }
        }

        if (count1 == 5 && count2 == 2){
            System.out.println("恭喜中奖一等奖！");
        } else if (count1 == 5 && count2 == 1){
            System.out.println("恭喜中奖二等奖！");
        } else if (count1 == 5 && count2 == 0){
            System.out.println("恭喜中奖三等奖！");
        } else if (count1 == 4 && count2 == 2){
            System.out.println("恭喜中奖四等奖！");
        } else if (count1 == 4 && count2 == 1){
            System.out.println("恭喜中奖五等奖！");
        } else if (count1 == 4 && count2 == 0){
            System.out.println("恭喜中奖六等奖！");
        } else {
            System.out.println("未中奖");
        }
    }
    public static void printPrize(int[] prizeNumber){
        System.out.print("[");
        for (int i=0; i<prizeNumber.length; i++){
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(prizeNumber[i]);
        }
        System.out.println("]");
    }
}
