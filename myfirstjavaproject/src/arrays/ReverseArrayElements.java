package arrays;

public class ReverseArrayElements {

	public static void main(String[] args) {

		int[] arr = { 11, 12, 13, 14, 15, 16 };

		for (int i = 0; i < arr.length; i++) {

			int num = arr[i];
			int rev = 0;

			while (num > 0) {

				int rem = num % 10;
				rev = rev * 10 + rem;
				num = num / 10;
			}
			arr[i] = rev;
		}
		System.out.println("Reveresed Array:");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]+" ");
		}
	}

}
