package class06testCode;

public class scase {

    public static void main(String[] args) {
        int[] sales = {120, 80, 150, 200, 90, 150, 60, 200, 110, 140};
        if (sales.length == 0) return;
        statistics(sales);
    }
    public static void statistics(int[] sales) {
        double total = 0;
        double average = 0;
        int max = sales[0];
        int min = sales[0];
        int maxDay = 1;
        int bigAverage = 0;
        int smallAverage = 0;
        int maxCount = 0;
        for (int i=0; i<sales.length; i++){
            total += sales[i];
            if (max < sales[i]){
                max = sales[i];
            }
            if (min > sales[i]){
                min = sales[i];
            }
        }
        average = total / sales.length;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] > average) {
                bigAverage++;
            } else if(sales[i] < average) {
                smallAverage++;
            }
            if (sales[i] == max) {
                maxCount++;
                maxDay = i + 1;
                System.out.println("最高销售额为出现的日期" + maxDay + "日");
            }
        }
        System.out.println("销售总额：" + total);
        System.out.println("平均销售额：" + average);
        System.out.println("最高销售额：" + max );
        System.out.println("最低销售额：" + min );
        System.out.println("高于平均销售额的天数为：" + bigAverage);
        System.out.println("低于平均销售额的天数为：" + smallAverage);
        System.out.println("最高销售额为出现的次数" + maxCount);
    }
}
