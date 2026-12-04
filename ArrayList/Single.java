package ArrayList;

public class Single {

    public static void main(String[] args) {

        int[] nums = {1,2,1,3,2,5};

        for (int i = 0; i < nums.length; i++) {

            int count = 0;

            for (int j = 0; j < nums.length; j++) {

                if (nums[i] == nums[j]) {
                    count++;
                }
            }

            if (count == 1) {
                System.out.println(nums[i]);
                return;
            }
        }

        System.out.println(-1);
    }
}