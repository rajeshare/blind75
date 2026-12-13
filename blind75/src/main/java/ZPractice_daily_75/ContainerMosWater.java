package ZPractice_daily_75;

public class ContainerMosWater {

    public static void main(String[] args) {
        int[] num={1,8,6,2,5,4,8,3,7};
        int res=maxArea(num);
        System.out.println(res);

    }
    public static int maxArea(int[] height) {

        int left = 0;
        int right = height.length-1;
        int maxArea = 0;

        while(left<right){
            int area=Math.min(height[left],height[right])*(right-left);
             maxArea=Math.max(maxArea,area);
             if(height[left]<height[right]){
                 left++;
             }   else{
                 right--;
             }
        }
        return maxArea;

    }
}
