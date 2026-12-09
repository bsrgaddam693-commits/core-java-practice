package arrays;

public class Round {

	public static void main(String[] args) {

		int[] arr = { 99, 95, 71, 84, 81, 75, 60 };

		for (int i = 0; i < arr.length; i++) {
			int rem = arr[i] % 10;
			if (rem >= 5) {
				arr[i] = arr[i] + (10 - rem);
			} else {
				arr[i] = arr[i] - rem;
			}
		}
		System.out.print("{");
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]);
			if (i < arr.length - 1) {
				System.out.print(",");

			}
		}

		System.out.print("}");
	}

}
