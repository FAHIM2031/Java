public class array {
    public static void main() {
//        int nums[]= {3,7,2,4};
//        int nums[]=new int[4]; // initially all values of array is 0
//        nums[1]=6;
//        for(int i=0;i<4;i++)
//        {
//            System.out.println(nums[i]);
//        }
        int nums[][]=new int[3][4];

        for(int i=0;i<3;i++)
        {
            for (int j=0;j<4;j++)
            {
                nums[i][j] = (int) (Math.random() * 10); //generate the random values
                System.out.println(nums[i][j]);
            }
        }


        for(int i=0;i<3;i++)
        {
            for(int j=0;j<4;j++)
            {
                System.out.println(nums[i][j]);
            }
            System.out.println();
        }

        for(int n[]: nums)
        {
            for(int m:n)
            {
                System.out.println(m+" ");
            }
            System.out.println();
        }
    }
}