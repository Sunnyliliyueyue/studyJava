package class06;

public class middleNumber {
    public static void main(String[] args) {
        int[] arr1 = {1,3,5,7,9};
        int[] arr2 = {2,4};
        // 1. 创建一个新的数组 数组的长度是arr1.length + arr2.length
        int[] arr = new int[arr1.length + arr2.length];
        // 2. 声明两个指针初始值分别是0代表下标
        int index1 = 0;
        int index2 = 0;
        // 3. 找到指针指向最小的那一个（因为是顺序排序）添加到新的数组中
        for (int i=0; i<arr.length; i++){
            // 4. 索引越界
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
            if (arr1[index1] > arr2[index2]){
                arr[i] = arr2[index2];
                index2++;
            } else {
                arr[i] = arr1[index1];
                index1++;
            }
        }
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]);
        }
    }
}
