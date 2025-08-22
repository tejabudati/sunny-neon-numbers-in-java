package com.inclass;

public class SunnyNum {
	//A Sunny number is a number for which the next number is a perfect square.
	//8 is a Sunny number because 8 + 1 = 9, and 9 is a perfect square.

	public static void main(String[] args) {
		int num=8;
		int i=1;
		while(i<=num) {
			if (((i*i)-1)==num) {
				System.out.println(num + " Is A Sunny Number");
				break;
			}else if(i==num){
				System.out.println(num + " Is Not A Sunny Number");
				break;
			}
			i++;
		}
	}
	
}
