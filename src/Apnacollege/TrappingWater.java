package Apnacollege;

public class TrappingWater {
public static void main(String[] args) {
	int[]height= {1,8,6,2,5,4,8,3,7};
	int st=0;
	int end=height.length-1;
	int maxWater=0;
	
	while(st<end) {
		int width=end-st;
		int h=Math.min(height[st], height[end]);
		int Area=h*width;
		maxWater=Math.max(maxWater, Area);
		if(height[st]<height[end]) {
			st++;
		}
		else {
			end--;
		}
	}
	System.out.println(maxWater);
}
}
