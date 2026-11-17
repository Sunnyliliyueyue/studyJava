package class06;

public class DeleteData {
    public static void main(String[] args) {
        int [] nums = {3,2,2,3};
        int val = 3;
        int slow = 0;
        int fast = 0;
       while (fast < nums.length){
           if(nums[fast] != nums[val]){
               nums[slow] = nums[fast];
               slow++;
           }
           fast++;
       }
       for (int i=0; i<slow; i++){
           System.out.print(nums[i] + " ");
       }
       System.out.println();
       System.out.println("有效个数有：" + slow);
    }
}
