package class06;

public class runy {
    public static void main(String[] args) {
        int[] height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}; // 6
        int[] leftArr = new int[12]; // [0, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3]
        int[] rightArr = new int[12]; // [1, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3]
        int leftMax = height[0];
        int rightMax = height[height.length-1];
        int[] minArr = new int[12];
        int sum = 0;
        for (int i=0; i< leftArr.length; i++){
            if(leftMax < height[i]){
                leftMax = height[i];
            }
            leftArr[i] = leftMax;
        }

            for (int j=height.length-1; j>=0;j--){
                if (rightMax < height[j]) {
                    rightMax = height[j];
                }
                rightArr[j] = rightMax;
            }


        for (int i=0; i<leftArr.length; i++){
            minArr[i] = Math.min(leftArr[i], rightArr[i]);
        }
        for(int i=0; i<minArr.length; i++){
            minArr[i] -= height[i];
            sum += minArr[i];
        }
        for (int i=0; i<leftArr.length;i++){
            System.out.print(leftArr[i]);
        }
        System.out.println(' ');
        for (int i=0; i<rightArr.length;i++){
            System.out.print(rightArr[i]);
        }
        System.out.println("最多能接" + sum + "水");
    }
}
//

