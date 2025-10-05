package programmsOnArrays;

import java.lang.reflect.Array;
import java.util.Arrays;

public class SortingOfArray {

	public static void main(String[] args) {
		int a[]= {100,200,300,500,700,400};
		System.out.println("Before Sorting:" + Arrays.toString(a));//to read the arrays without using forloop
		Arrays.sort(a);
		System.out.println("After Sorting:"  + Arrays.toString(a));
		}

	}


