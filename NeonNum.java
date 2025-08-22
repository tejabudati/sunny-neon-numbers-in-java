package com.inclass;

public class NeonNum {
	//A Neon number is a number where the sum of digits of its square is equal to the number itself.
	//For example, 9 is a Neon number because 9² = 81, and 8 + 1 = 9.

	public static void main(String[] args) {
		
		int num=9;
		int square=num*num;
		int sum=0;
		for(int i=1;i<square;i++) {
			int rem=square%10;
			sum=sum+rem;
			square=square/10;
			if(sum==num) {
				break;
			}
		}
		if(sum==num) {
			System.out.println(num+" Is a Neon Number "+ sum);
		}else {
			System.out.println(num+" Is Not a Neon Number");
		}
	}
}
