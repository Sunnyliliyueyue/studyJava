package class06testCode;

public class rany {

    public static void main(String[] args) {
        int[] height = {3, 0, 2, 0, 4};

        System.out.println("最多能接" + trap(height) + "水");
    }
    public static int trap(int[] height) {
        if (height == null || height.length < 3) return 0;
        int[] leftArr = new int[height.length];
        int[] rightArr = new int[height.length];
        int leftMax = height[0];
        int rightMax = height[height.length-1];
        int sum = 0;
        for (int i = 0; i < leftArr.length; i++) {
            if (height[i] > leftMax){
                leftMax = height[i];
            }
            leftArr[i] = leftMax;
        }
        for (int j = height.length-1; j >= 0; j--) {
            if (height[j] > rightMax){
                rightMax = height[j];
            }
            rightArr[j] = rightMax;
        }

        for (int i = 0; i < height.length; i++) {
            int min = Math.min(leftArr[i], rightArr[i]);
            int weater = min - height[i];
            sum += weater;
        }
        return sum;
    }
}
