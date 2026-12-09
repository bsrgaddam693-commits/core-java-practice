package arrays;

public class Arrays1 {

	public static void main(String[] args) {

		// declaration
		int[] ages;

		// creation
		ages = new int[5];

		// initialization
		ages[0] = 21;
		ages[1] = 22;
		ages[2] = 23;
		ages[3] = 22;
		ages[4] = 21;

		// representation

		 for(int i=0;i<ages.length;i++) {
		 System.out.println(ages[i]);
		 }
		//System.out.println("Student ages:");
		//for (int age : ages) {
		//	System.out.println(age);
		//}
	}

}
