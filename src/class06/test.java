package class06;

import java.util.Random;
import java.util.Scanner;

public class test {
    // 删除数组元素
    /* public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 50};
        System.out.print("删除前的数组为：[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + (i == arr.length - 1 ? "" : ", "));
        }
        System.out.println("]");
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入需要删除的一个数字：");
        int num = scanner.nextInt();
        int shout = 0;
        int fast = 0;
        boolean flag = false;
        while (fast < arr.length) {
            if (arr[fast] == num && !flag){
                flag = true;
            } else{
                arr[shout] = arr[fast];
                shout++;
            }
            fast++;
        }
        if(!flag){
            System.out.println("输入的数字不存在于数组中！请重新输入！");
        }
        System.out.print("删除后的数组为：[");
        for (int i = 0; i < shout; i++) {
            System.out.print(arr[i] + (i == shout - 1 ? "" : ", "));
        }
        System.out.println("]");
    } **/

    // 发红包
    /* public static void main(String[] args) {
        /**
         * 现在有一个微信群，需要给 5 个人随机发放红包。
         *
         * 总金额：100 元。
         *
         * 要求：
         * 1. 创建一个长度为 5 的数组，保存每个人领取的红包金额。
         * 2. 每个人至少领取 1 元。
         * 3. 每个红包金额必须是整数元。
         * 4. 前 4 个人随机领取，最后一个人领取剩余金额。
         * 5. 所有红包金额相加必须等于 100 元。
         * 6. 每个人的金额不能为 0，也不能为负数。
         *
        int people = 5;
        int total = 100;
        if (people <= 0) {
            System.out.println("人数必须大于 0！");
            return;
        }
        if (total <= 0) {
            System.out.println("总金额必须大于 0！");
            return;
        }
        if (people > total) {
            System.out.println("人数不能大于总金额！");
            return;
        }
        int[] arr = generateRedPackets(total, people);
        printRedPackets(arr);
    }

    public static int[] generateRedPackets(int total, int people) {
        Random random = new Random();
        int[] arr1 = new int[people];
        int thisTotal = 0;
        for (int i=0; i< arr1.length-1;i++) {
            arr1[i] = random.nextInt(1, total- (arr1.length-i - 1) - thisTotal + 1);
            thisTotal += arr1[i];
        }
        arr1[arr1.length-1] = total - thisTotal;
        return arr1;
    }

    public static void printRedPackets(int[] arr) {
        int total = 0;
        for (int i=0; i< arr.length;i++) {
            total += arr[i];
            System.out.println("第" + (i+1) + "个人领取了" + arr[i] + "元");
        }
        System.out.println("实际发放总金额：" + total + "元");
    } **/

    // 二路归并找中位数
    public static void main(String[] args) {
        int[] arr1 = {1, 3, 5, 7};
        int[] arr2 = {2, 4, 6, 8};
        /**
         * 使用两个指针分别遍历两个数组。
         * 每次比较两个指针所指向的数字。
         * 将较小的数字放入新数组。
         * 某一个数组遍历结束后，将另一个数组剩余元素全部放入新数组。
         * 计算合并数组的中位数。
         * 不允许使用 Arrays.sort()。
         * */
        int[] arr = new int[arr1.length + arr2.length];
        int index1 = 0;
        int index2 = 0;
        int middle = 0;
        for (int i = 0; i < arr.length; i++) {
            if(index1 == arr1.length){
                arr[i] = arr2[index2];
                index2++;
                continue;
            }
            if (index2 == arr2.length){
                arr[i] = arr1[index1];
                index1++;
                continue;
            }
            if (arr1[index1] < arr2[index2]) {
                arr[i] = arr1[index1];
                index1++;
            } else {
                arr[i] = arr2[index2];
                index2++;
            }
        }
        if (arr.length % 2 !=0){
            middle = arr[arr.length / 2];
        } else {
            middle = (arr[arr.length / 2] + arr[arr.length / 2 - 1]) / 2;
        }

        System.out.print("合并后的数组为：[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + (i == arr.length - 1 ? "" : ", "));
        }
        System.out.println("]");
        System.out.println("中位数是"+ middle);
    }
}
